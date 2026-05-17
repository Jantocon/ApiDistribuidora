package com.distribuidoramx.crmdistribuidora.infrastructure.dto;

import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoRequest {
    private String clave;
    private String nombre;
    private Long tipoProductoId;
    private BigDecimal precio;
}
