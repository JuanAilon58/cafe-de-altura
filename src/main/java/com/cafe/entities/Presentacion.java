package com.cafe.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Data
public class Presentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPresentacion;

    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
}

