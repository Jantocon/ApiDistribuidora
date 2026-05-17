package com.distribuidoramx.crmdistribuidora.application.service;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.model.Proveedor;
import com.distribuidoramx.crmdistribuidora.domain.model.ProveedorProducto;
import com.distribuidoramx.crmdistribuidora.domain.ports.ProductoRepositoryPort;
import com.distribuidoramx.crmdistribuidora.domain.ports.ProveedorRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProveedorService {
    private final ProveedorRepositoryPort repository;
    public ProveedorService(
            ProveedorRepositoryPort repository){
            this.repository=repository;
    }
    public List<Proveedor> listarProveedores(){
        return repository.listarProveedores();
    }
    public ProveedorProducto guardarProducto(ProveedorProducto proveedorProducto){
        return repository.guardarProducto(proveedorProducto);
    }


}
