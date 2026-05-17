package com.distribuidoramx.crmdistribuidora.infrastructure.adapter;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;
import com.distribuidoramx.crmdistribuidora.domain.ports.TipoProductoRepositoryPort;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.TipoProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.repository.JpaTipoProductoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class TipoProductoRepositoryAdapter implements TipoProductoRepositoryPort {
    private final JpaTipoProductoRepository tipoProductoRepository;
    public TipoProductoRepositoryAdapter(JpaTipoProductoRepository jpaTipoRepository) {
        this.tipoProductoRepository= jpaTipoRepository;
    }
    @Override
    public List<TipoProducto> listarTipoProductos() {
        List<TipoProductoEntity> entities =
                tipoProductoRepository.findAll();
        return entities.stream()
                .map(entity -> new TipoProducto(
                        entity.getId(),
                        entity.getNombre()
                ))
                .toList();
    }
}
