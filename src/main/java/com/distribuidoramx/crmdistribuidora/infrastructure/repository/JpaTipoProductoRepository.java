package com.distribuidoramx.crmdistribuidora.infrastructure.repository;

import com.distribuidoramx.crmdistribuidora.infrastructure.entity.TipoProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTipoProductoRepository extends JpaRepository<TipoProductoEntity, Long> {
}