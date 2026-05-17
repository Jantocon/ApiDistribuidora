package com.distribuidoramx.crmdistribuidora.domain.ports;
import com.distribuidoramx.crmdistribuidora.domain.model.Producto;

import java.util.List;

public interface ProductoRepositoryPort {
    Producto guardar(Producto producto);
    Producto findByClaveAndTipoProducto_Id(String clave, Long idTipoProducto);
    Producto editarProducto(Long id, Producto producto);
    void eliminarProducto(Long id);
    List<Producto> listarProductos();
}