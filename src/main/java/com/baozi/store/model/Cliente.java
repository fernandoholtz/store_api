package com.baozi.store.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 75]

    private String nome; // [cite: 76]
    private LocalDate clienteDesde; // [cite: 77]
}