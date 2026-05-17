package com.distribuidoramx.crmdistribuidora.infrastructure.adapter;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.model.Proveedor;
import com.distribuidoramx.crmdistribuidora.domain.model.ProveedorProducto;
import com.distribuidoramx.crmdistribuidora.domain.ports.ProveedorRepositoryPort;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProveedorEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProveedorProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.TipoProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.repository.JpaProveedorProductoRepository;
import com.distribuidoramx.crmdistribuidora.infrastructure.repository.JpaProveedorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ProveedorRepositoryAdapter implements ProveedorRepositoryPort {
    private final JpaProveedorRepository proveedorRepository;
    private final JpaProveedorProductoRepository jpaProveedorProductoRepository;

    public ProveedorRepositoryAdapter(JpaProveedorRepository jpaProveedorRepository, JpaProveedorProductoRepository jpaProveedorProductoRepository) {
        this.proveedorRepository= jpaProveedorRepository;
        this.jpaProveedorProductoRepository = jpaProveedorProductoRepository;
    }
    @Override
    public List<Proveedor> listarProveedores() {
        List<ProveedorEntity> entities =
                proveedorRepository.findAll();
        return entities.stream()
                .map(entity -> new Proveedor(
                        entity.getId(),
                        entity.getNombre()
                ))
                .toList();
    }


    @Override
    public ProveedorProducto guardarProducto(
            ProveedorProducto proveedorProducto) {
        ProveedorEntity proveedorEntity = proveedorRepository.getReferenceById(proveedorProducto.getId_proveedor());
        ProductoEntity productoEntity = new ProductoEntity();

        productoEntity.setId(proveedorProducto.getId_producto());
        ProveedorProductoEntity entity = new ProveedorProductoEntity();
        entity.setClaveInterna(
                proveedorProducto.getClaveInterna()
        );
        entity.setProveedor(proveedorEntity
        );
        entity.setProoducto(
                productoEntity
        );
        entity.setCosto(proveedorProducto.getCosto()
        );
        ProveedorProductoEntity saved =
                jpaProveedorProductoRepository.save(entity);
        return new ProveedorProducto(
                saved.getId(),
                saved.getClaveInterna(),
                proveedorProducto.getId_proveedor(),
                proveedorProducto.getId_producto(),
                saved.getCosto()
        );
    }
}
