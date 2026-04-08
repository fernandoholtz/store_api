package com.baozi.store.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Data
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 63]

    private String nome; // [cite: 64]
    private BigDecimal preco; // [cite: 65]
    private Boolean estoque; // [cite: 66]
}