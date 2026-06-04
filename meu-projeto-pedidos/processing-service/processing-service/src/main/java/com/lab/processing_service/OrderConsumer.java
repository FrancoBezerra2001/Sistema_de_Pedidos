package com.lab.processingservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private final OrderRepository repository;

    public OrderConsumer(OrderRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "pedidos", groupId = "grupo-processamento")
    public void consume(String message) {
        System.out.println("Processing-Service: Salvando no MongoDB -> " + message);
        OrderDocument document = new OrderDocument(message);
        repository.save(document);
    }
}