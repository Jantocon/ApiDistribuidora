package com.distribuidoramx.crmdistribuidora.infrastructure.controller;

import com.distribuidoramx.crmdistribuidora.application.service.TipoProductoService;
import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;
import com.distribuidoramx.crmdistribuidora.infrastructure.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipoproducto")
public class TipoProductoController {
    private final TipoProductoService service;
    public TipoProductoController(
            TipoProductoService service) {
        this.service = service;
    }
    @GetMapping("/listado")
    public ResponseEntity<ApiResponse<List<TipoProducto>>>
    listar() {
        List<TipoProducto> tipoProductos =
                service.listarTipoProductos();
        ApiResponse<List<TipoProducto>> response =
                new ApiResponse<>(
                        200,
                        "Listado de productos",
                        tipoProductos
                );
        return ResponseEntity.ok(response);
    }
}