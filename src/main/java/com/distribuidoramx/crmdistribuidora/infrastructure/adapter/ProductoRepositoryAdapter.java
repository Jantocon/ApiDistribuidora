package com.distribuidoramx.crmdistribuidora.infrastructure.adapter;

import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.ports.ProductoRepositoryPort;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.entity.TipoProductoEntity;
import com.distribuidoramx.crmdistribuidora.infrastructure.repository.JpaProductoRepository;
import com.distribuidoramx.crmdistribuidora.infrastructure.repository.JpaTipoProductoRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepositoryAdapter implements ProductoRepositoryPort {

    private final JpaProductoRepository jpaRepository;
    private final JpaTipoProductoRepository tipoProductoRepository;


    public ProductoRepositoryAdapter(JpaProductoRepository jpaRepository, JpaTipoProductoRepository jpaTipoRepository) {
        this.jpaRepository = jpaRepository;
        this.tipoProductoRepository= jpaTipoRepository;
    }

    @Override
    public Producto guardar(Producto producto) {
        ProductoEntity entity = new ProductoEntity();
        entity.setNombre(producto.getNombre());
        entity.setClave(producto.getClave());
        entity.setPrecio(producto.getPrecio());
        TipoProductoEntity tipo = tipoProductoRepository.findById(producto.getTipoProductoId())
                .orElseThrow(() -> new RuntimeException("TipoProducto no existe"));
        entity.setTipoProducto(tipo);

        ProductoEntity saved = jpaRepository.save(entity);

        Producto result = new Producto();
        result.setId(saved.getId());
        result.setNombre(saved.getNombre());
        result.setClave(saved.getClave());

        return result;
    }

    @Override
    public Producto findByClaveAndTipoProducto_Id(String clave, Long idTipoProducto) {

            ProductoEntity entity =
                    jpaRepository.findByClaveAndTipoProducto_Id(
                            clave,
                            idTipoProducto
                    ).orElseThrow(() ->
                            new RuntimeException(
                                    "Relación no encontrada"));
        return new Producto(
                entity.getId(),
                entity.getClave(),
                entity.getNombre(),
                entity.getTipoProducto().getId(),
                entity.getPrecio()
        );
    }
    @Override
    public Producto editarProducto(
            Long id,
            Producto producto){

        ProductoEntity entity =
                jpaRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Producto no encontrado"));

        entity.setClave(producto.getClave());
        entity.setNombre(producto.getNombre());
        entity.setPrecio(producto.getPrecio());

        ProductoEntity actualizado =
                jpaRepository.save(entity);

        return new Producto(
                actualizado.getId(),
                actualizado.getClave(),
                actualizado.getNombre(),
                actualizado.getTipoProducto().getId(),
                actualizado.getPrecio()
        );
    }

    @Override
    public void eliminarProducto(Long id){
        if(!jpaRepository.existsById(id)){

            throw new RuntimeException(
                    "Producto no encontrado");
        }
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Producto> listarProductos() {
        List<ProductoEntity> entities =
                jpaRepository.findAll();
        return entities.stream()
                .map(entity -> new Producto(
                        entity.getId(),
                        entity.getClave(),
                        entity.getNombre(),
                        entity.getTipoProducto().getId(),
                        entity.getPrecio()
                ))
                .toList();
    }


}