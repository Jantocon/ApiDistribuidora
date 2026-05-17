package com.distribuidoramx.crmdistribuidora.application.service;

import org.springframework.stereotype.Service;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.ports.ProductoRepositoryPort;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepositoryPort repository;

    public ProductoService(
            ProductoRepositoryPort repository){
        this.repository=repository;
    }
    public Producto guardarProducto(
            Producto producto){
        return repository.guardar(producto);
    }
    public Producto buscarProducto(String clave , Long idTipoProducto){
        return repository.findByClaveAndTipoProducto_Id(clave,idTipoProducto);
    }
    public void eliminarProducto(Long idProducto){
        repository.eliminarProducto(idProducto);
    }
    public Producto editarProducto(Long id, Producto producto){
        return repository.editarProducto(id,producto);
    }
    public List<Producto> listarProductos(){
        return repository.listarProductos();
    }


}