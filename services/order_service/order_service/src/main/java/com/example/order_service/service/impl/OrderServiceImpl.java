package com.example.order_service.service.impl;

import com.example.order_service.clients.ProductClient;
import com.example.order_service.clients.PromotionClient;
import com.example.order_service.clients.dto.request.LockProductItem;
import com.example.order_service.clients.dto.request.LockProductRequest;
import com.example.order_service.clients.dto.request.ProductFilter;
import com.example.order_service.clients.dto.response.ProductRes;
import com.example.order_service.clients.dto.response.PromotionRes;
import com.example.order_service.consumer.dto.OrderChangedStatusEvent;
import com.example.order_service.dto.request.CreateOrderRequest;
import com.example.order_service.dto.request.OrderItemDTO;
import com.example.order_service.dto.request.OrderUpdateRequest;
import com.example.order_service.dto.response.OrderResponse;
import com.example.order_service.entity.Order;
import com.example.order_service.entity.OrderItem;
import com.example.order_service.entity.OrderStatus;
import com.example.order_service.event.OrderCreatedEvent;
import com.example.order_service.exception.ApplicationException;
import com.example.order_service.mapper.OrderMapper;
import com.example.order_service.repository.OrderItemRepository;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.service.OrderItemService;
import com.example.order_service.service.OrderService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final ProductClient productClient;
    private final PromotionClient promotionClient;

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    private final OrderMapper orderMapper;

    private final KafkaTemplate<String, Object> kafkaTemplate;


    @Override
    @Transactional
    public OrderResponse create(CreateOrderRequest request, String promotionCode) {

        //lấy danh sách Item của req
        List<OrderItemDTO> orderItemDTOS = request.getOrderItems();
        List<String> productIds = new ArrayList<>();
        for(OrderItemDTO orderItemDTO : orderItemDTOS){
            productIds.add(orderItemDTO.getProductId());
        }
        List<ProductRes> productRes = getProductFromProductService(productIds);

        Map<String, ProductRes> productMap = new HashMap<>();
        for(ProductRes product : productRes){
            productMap.put(product.getId(), product);
        }

        int totalAmount = calculateTotalAmountAndValidate(orderItemDTOS, productMap, promotionCode);

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setStatus(OrderStatus.NEW.name());
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);
        // tạo order -> từ order set orderItem -> save
        saveOrderItems(savedOrder, orderItemDTOS, productMap, promotionCode);

        return orderMapper.toOrderResponse(savedOrder);
    }

    @Transactional
    @Override
    public OrderResponse updateStatus(OrderChangedStatusEvent orderChangedStatusEvent){

        Order order = orderRepository.findById(orderChangedStatusEvent.getOrderId())
                .orElseThrow(() -> new ApplicationException("Can not find order "));

        order.setStatus(orderChangedStatusEvent.getStatus());

        orderRepository.save(order);


        return orderMapper.toOrderResponse(order);
    }

    private int calculateTotalAmountAndValidate(List<OrderItemDTO> orderItemDTOS, Map<String, ProductRes> productMap, String promotionCode){

         var promotionRes = promotionClient.getByCode(promotionCode);

        //tính totalAmount
        int totalAmount = 0;

        List<OrderItem> orderItemList = new ArrayList<>();

        for(OrderItemDTO orderItemDTO : orderItemDTOS) {

            // ProductId trong order Item
            String productId = orderItemDTO.getProductId();

            //Đối tượng product tương ứng
            ProductRes product = productMap.get(productId);

            //validate san phâm có tồn tại không và còn stock không
            if (product == null) {
                throw new ApplicationException("product id: " + productId + "not exists");
            }
            if (product.getStock() < orderItemDTO.getQuantity()) {
                throw new ApplicationException("Product out of stock");
            }

            totalAmount += productMap.get(productId).getPrice() * orderItemDTO.getQuantity();

        }
        if(promotionRes == null){
            throw new ApplicationException("promotion is not exists");
        }
        else if(totalAmount < promotionRes.getMinOrderValue()){
            throw new ApplicationException("promotion is not enough amount to apply " + promotionCode);
        }

        if("PERCENT".equals(promotionRes.getDiscountType())){

            float promotionPrecent = Float.valueOf(promotionRes.getDiscountValue())/100;
            totalAmount -= (int) (totalAmount* promotionPrecent);

        } else if("AMOUNT".equals(promotionRes.getDiscountType())){
            totalAmount -= promotionRes.getDiscountValue();
        }

        return totalAmount;
    }

    private void saveOrderItems(Order createdOrder, List<OrderItemDTO> orderItemDTOS, Map<String, ProductRes> productMap, String promotionCode) {
        String orderId = createdOrder.getId();

        List<OrderItem> orderItemList = new ArrayList<>();

        List<LockProductItem> lockProductItems = new ArrayList<>();

        for(OrderItemDTO orderItemDTO : orderItemDTOS){
            ProductRes product = productMap.get(orderItemDTO.getProductId());

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getId());
            orderItem.setPrice(product.getPrice());
            orderItem.setQuantity(orderItemDTO.getQuantity());
            orderItem.setOrderId(orderId);

            orderItemList.add(orderItem);
            LockProductItem lockItem = new LockProductItem();
            lockItem.setProductId(orderItemDTO.getProductId());
            lockItem.setQuantity(orderItemDTO.getQuantity());
            lockProductItems.add(lockItem);
        }
        //productClient.lock(new LockProductRequest(lockProductItems));

        //publish kafka message
        OrderCreatedEvent orderCreatedEvent = orderMapper.toEvent(createdOrder);
        orderCreatedEvent.setOrderItems(orderItemList);
        orderCreatedEvent.setPromotionCode(promotionCode);
        kafkaTemplate.send("order_created", orderCreatedEvent);
        log.info("publish new order success to order_created: [{}]", orderCreatedEvent);

        orderItemRepository.saveAll(orderItemList);
    }

    public List<ProductRes> getProductFromProductService(List<String> productIds ){

        //Map Danh sách Product với ProductFilter để đúng kiểu
        ProductFilter productFilter = ProductFilter.builder()
                .ids(productIds)
                .build();

        //Danh sách Sản phẩm lấy từ productService
        List<ProductRes> productRes = productClient.search(productFilter);

        return productRes;
    }

}
