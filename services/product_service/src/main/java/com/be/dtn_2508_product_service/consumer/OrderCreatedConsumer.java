package com.be.dtn_2508_product_service.consumer;


import com.be.dtn_2508_product_service.consumer.dto.OrderCreatedEvent;
import com.be.dtn_2508_product_service.dto.request.LockProductItem;
import com.be.dtn_2508_product_service.dto.request.LockProductRequest;
import com.be.dtn_2508_product_service.event.OrderChangedStatusEvent;
import com.be.dtn_2508_product_service.event.OrderStatus;
import com.be.dtn_2508_product_service.service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer  {

    private final ProductService productService;
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "order_created")
    @RetryableTopic(
            attempts = "4",
            backoff = @Backoff(delay = 2000, multiplier = 2)
    )
    public void handleOrderCreatedEvent(String orderString) throws JsonProcessingException, InterruptedException {
        OrderCreatedEvent orderCreatedEvent = objectMapper.readValue(orderString, OrderCreatedEvent.class);

        log.info("Receive order message {}", orderCreatedEvent);

//        if(orderCreatedEvent != null){
//            throw new ApplicationException("Customize exception");
//        }

        List<LockProductItem> lockProductItems = new ArrayList<>();

        orderCreatedEvent.getOrderItems().forEach( orderItem -> {
            LockProductItem lockProductItem = new LockProductItem();
            lockProductItem.setQuantity(orderItem.getQuantity());
            lockProductItem.setProductId(orderItem.getProductId());

            lockProductItems.add(lockProductItem);
        });

        LockProductRequest lockProductRequest = new LockProductRequest();
        lockProductRequest.setLockProductItems(lockProductItems);

        productService.lock(lockProductRequest);

        log.info("success to lock product item of {}", orderCreatedEvent.getId());

        //Publish change status event:
        // publish event to change order Status NEW -> CONFIRM
        OrderChangedStatusEvent orderChangedStatusEvent = new OrderChangedStatusEvent();
        orderChangedStatusEvent.setOrderId(orderCreatedEvent.getId());
        orderChangedStatusEvent.setPreviousStatus(orderCreatedEvent.getStatus());
        orderChangedStatusEvent.setStatus(OrderStatus.CONFIRM.toString());

        kafkaTemplate.send("product_lock", orderChangedStatusEvent);

        log.info("publish new order status success to order-status-changed: [{}]",orderChangedStatusEvent );

    }
}
