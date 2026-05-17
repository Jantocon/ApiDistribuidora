package com.distribuidoramx.crmdistribuidora.infrastructure.repository;

import com.distribuidoramx.crmdistribuidora.infrastructure.entity.ProveedorProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProveedorProductoRepository
        extends JpaRepository<ProveedorProductoEntity,Long> {
}
