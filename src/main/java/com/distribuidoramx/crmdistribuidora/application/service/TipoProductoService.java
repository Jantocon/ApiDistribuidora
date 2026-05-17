package com.distribuidoramx.crmdistribuidora.application.service;
import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;
import com.distribuidoramx.crmdistribuidora.domain.ports.TipoProductoRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TipoProductoService {

    private final TipoProductoRepositoryPort repository;

    public TipoProductoService(
            TipoProductoRepositoryPort repository){
        this.repository=repository;
    }
    public List<TipoProducto> listarTipoProductos(){
        return repository.listarTipoProductos();
    }
}
