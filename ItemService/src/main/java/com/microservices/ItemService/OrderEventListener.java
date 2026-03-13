package com.microservices.ItemService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventListener {
    private static final Logger logger = LoggerFactory.getLogger(OrderEventListener.class);

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consume(String order) {
        logger.info("Inventory updated for order. Event received: {}", order);
    }
}