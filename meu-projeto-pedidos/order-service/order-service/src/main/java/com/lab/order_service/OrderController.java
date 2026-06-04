package com.lab.orderservice;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "pedidos";

    public OrderController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String createOrder(@RequestBody Map<String, Object> orderData) {
        // Converte o JSON dinâmico recebido em string para enviar ao Kafka
        String payload = orderData.toString(); 
        kafkaTemplate.send(TOPIC, payload);
        return "Pedido enviado para o Kafka: " + payload;
    }
}