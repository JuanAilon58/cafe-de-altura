package com.cafe.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    private String nombre;
    private String telefono;

    @Column(unique = true)
    private String correo;

    private String direccion;
}
