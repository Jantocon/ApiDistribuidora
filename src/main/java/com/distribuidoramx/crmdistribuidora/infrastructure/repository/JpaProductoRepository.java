package com.distribuidoramx.crmdistribuidora.infrastructure.repository;

import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaProductoRepository
        extends JpaRepository<ProductoEntity,Long> {
    Optional<ProductoEntity> findByClaveAndTipoProducto_Id(
            String clave,
            Long idTipoProducto
    );
}