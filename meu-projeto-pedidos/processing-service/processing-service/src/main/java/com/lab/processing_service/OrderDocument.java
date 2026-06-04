package com.lab.processingservice;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.UUID;

@Document(collection = "pedidos")
public class OrderDocument {
    
    @Id
    private String id;
    private String conteudoPedido;

    public OrderDocument() {}

    public OrderDocument(String conteudoPedido) {
        this.id = UUID.randomUUID().toString();
        this.conteudoPedido = conteudoPedido;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getConteudoPedido() { return conteudoPedido; }
    public void setConteudoPedido(String conteudoPedido) { this.conteudoPedido = conteudoPedido; }
}