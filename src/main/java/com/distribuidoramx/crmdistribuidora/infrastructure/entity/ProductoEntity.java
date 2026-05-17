package com.distribuidoramx.crmdistribuidora.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name="producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String clave;
    @ManyToOne
    @JoinColumn(name="id_tipoproducto")
    private TipoProductoEntity tipoProducto;
    private BigDecimal precio;

}