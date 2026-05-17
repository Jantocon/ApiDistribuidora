package com.distribuidoramx.crmdistribuidora.infrastructure.controller;

import com.distribuidoramx.crmdistribuidora.application.service.ProveedorService;
import com.distribuidoramx.crmdistribuidora.application.service.TipoProductoService;
import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.domain.model.Proveedor;
import com.distribuidoramx.crmdistribuidora.domain.model.ProveedorProducto;
import com.distribuidoramx.crmdistribuidora.domain.model.TipoProducto;
import com.distribuidoramx.crmdistribuidora.infrastructure.dto.ApiResponse;
import com.distribuidoramx.crmdistribuidora.infrastructure.dto.ProductoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorController {
    private final ProveedorService service;
    public ProveedorController(
            ProveedorService service) {
        this.service = service;
    }
    @GetMapping("/listado")
    public ResponseEntity<ApiResponse<List<Proveedor>>>
    listar() {
        List<Proveedor> proveedores =
                service.listarProveedores();
        ApiResponse<List<Proveedor>> response =
                new ApiResponse<>(
                        200,
                        "Listado de proveedores",
                        proveedores
                );
        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ProveedorProducto agregarProducto(
            @RequestBody ProveedorProducto request){
        ProveedorProducto pp= new ProveedorProducto(
                null,
                request.getClaveInterna(),
                request.getId_proveedor(),
                request.getId_producto(),
                request.getCosto()
        );
        return service.guardarProducto(
                pp
        );
    }
}