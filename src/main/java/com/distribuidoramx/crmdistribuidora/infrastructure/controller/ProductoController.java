package com.distribuidoramx.crmdistribuidora.infrastructure.controller;

import com.distribuidoramx.crmdistribuidora.application.service.ProductoService;
import com.distribuidoramx.crmdistribuidora.domain.model.Producto;
import com.distribuidoramx.crmdistribuidora.infrastructure.dto.ApiResponse;
import com.distribuidoramx.crmdistribuidora.infrastructure.dto.ProductoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(
            ProductoService service){

        this.service=service;
    }
    @PostMapping
    public Producto agregar(
            @RequestBody ProductoRequest request){
        Producto producto= new Producto(
                        null,
                        request.getClave(),
                        request.getNombre(),
                        request.getTipoProductoId(),
                        request.getPrecio()
                );

        return service.guardarProducto(
                producto
        );
    }
    @GetMapping
    public Producto buscar(
            @RequestParam String clave,
            @RequestParam Long idTipoProducto) {
        return service.buscarProducto(clave, idTipoProducto);
    }
    @PutMapping("/{id}")
    public Producto editar(@PathVariable Long id, @RequestBody ProductoRequest request){
        Producto producto = new Producto(
                id,
                request.getClave(),
                request.getNombre(),
                request.getTipoProductoId(),
                request.getPrecio()
        );
        return service.editarProducto(id, producto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminarProducto(id);
    }

    @GetMapping("/listado")
    public ResponseEntity<ApiResponse<List<Producto>>>
    listar() {
        List<Producto> productos =
                service.listarProductos();
        ApiResponse<List<Producto>> response =
                new ApiResponse<>(
                        200,
                        "Listado de productos",
                        productos
                );
        return ResponseEntity.ok(response);
    }

}