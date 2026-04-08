package com.baozi.store.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 80]

    private Long clienteId; // [cite: 81]
    private Long produtoId; // [cite: 82]
    private Integer quantidade; // [cite: 83]
}