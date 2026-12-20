package com.franquicias.api.controller;
import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.request.ProductoRequest;
import com.franquicias.api.dto.request.StockRequest;
import com.franquicias.api.dto.response.ProductoResponse;
import com.franquicias.api.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/sucursales/{sucursalId}/productos")
    public ResponseEntity<ProductoResponse> crear(
            @PathVariable Long sucursalId,
            @Valid @RequestBody ProductoRequest request) {
        ProductoResponse respuesta = productoService.crear(sucursalId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
    @GetMapping("/sucursales/{sucursalId}/productos")
    public ResponseEntity<List<ProductoResponse>> listarPorSucursal(@PathVariable Long sucursalId) {
        return ResponseEntity.ok(productoService.listarPorSucursal(sucursalId));
    }
    @GetMapping("/productos/{id}")
    public ResponseEntity<ProductoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }
    @PutMapping("/productos/{id}/stock")
    public ResponseEntity<ProductoResponse> actualizarStock(
            @PathVariable Long id,
            @Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(productoService.actualizarStock(id, request));
    }
    @PatchMapping("/productos/{id}/nombre")
    public ResponseEntity<ProductoResponse> actualizarNombre(
            @PathVariable Long id,
            @Valid @RequestBody NombreRequest request) {
        return ResponseEntity.ok(productoService.actualizarNombre(id, request));
    }
    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
