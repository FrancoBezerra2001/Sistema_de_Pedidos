package com.lab.printservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderPrintConsumer {

    @KafkaListener(topics = "pedidos", groupId = "grupo-impressao")
    public void consume(String message) {
        System.out.println("\n========================================");
        System.out.println("PRINT-SERVICE LOG: Impressora de Pedidos");
        System.out.println("Dados do Pedido: " + message);
        System.out.println("Status: [IMPRESSO COM SUCESSO]");
        System.out.println("========================================\n");
    }
}