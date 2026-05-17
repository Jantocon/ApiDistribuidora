package com.distribuidoramx.crmdistribuidora.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="tipo_producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoProductoEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nombre;

}
