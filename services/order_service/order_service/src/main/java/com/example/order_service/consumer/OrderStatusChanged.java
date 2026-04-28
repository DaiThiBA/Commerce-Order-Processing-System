package com.example.order_service.consumer;


import com.example.order_service.consumer.dto.OrderChangedStatusEvent;
import com.example.order_service.service.OrderService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor

public class OrderStatusChanged {
    private final OrderService orderService;
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "order-status-changed")
    public void handleOrderStatusChangedEvent(String orderString) throws JsonProcessingException {
        OrderChangedStatusEvent orderChangedStatusEvent = objectMapper.readValue(orderString, OrderChangedStatusEvent.class);

        log.info("Receive order status change message {}", orderChangedStatusEvent);


        orderService.updateStatus(orderChangedStatusEvent);

        log.info("success to change order status of {}", orderChangedStatusEvent.getOrderId());
    }

}
