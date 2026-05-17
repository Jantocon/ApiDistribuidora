package com.distribuidoramx.crmdistribuidora.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    private Long id;
    private String clave;
    private String nombre;
    private Long tipoProductoId;
    private BigDecimal precio;
}
