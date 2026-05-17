package com.distribuidoramx.crmdistribuidora.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Entity
@Table(name="proveedor_producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorProductoEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String claveInterna;
    @ManyToOne
    @JoinColumn(name="id_proveedor")
    private ProveedorEntity proveedor;
    @ManyToOne
    @JoinColumn(name="id_producto")
    private ProductoEntity prooducto;
    private BigDecimal costo;
}
