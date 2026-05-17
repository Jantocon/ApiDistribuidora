package com.distribuidoramx.crmdistribuidora.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProveedorProducto {
    private Long id;
    private String claveInterna;
    private Long id_proveedor;
    private Long id_producto;
    private BigDecimal costo;
}
