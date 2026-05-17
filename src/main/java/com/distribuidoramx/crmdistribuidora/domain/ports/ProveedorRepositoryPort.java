package com.distribuidoramx.crmdistribuidora.domain.ports;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.model.Proveedor;
import com.distribuidoramx.crmdistribuidora.domain.model.ProveedorProducto;

import java.util.List;

public interface ProveedorRepositoryPort {
    List<Proveedor> listarProveedores();
    ProveedorProducto guardarProducto(ProveedorProducto proveedorProducto);
}
