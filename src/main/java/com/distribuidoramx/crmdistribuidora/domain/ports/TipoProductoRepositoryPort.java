package com.distribuidoramx.crmdistribuidora.domain.ports;

import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;

import java.util.List;

public interface TipoProductoRepositoryPort {
    List<TipoProducto> listarTipoProductos();

}
