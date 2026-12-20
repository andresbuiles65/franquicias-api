package com.franquicias.api.controller;

import com.franquicias.api.dto.request.FranquiciaRequest;
import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.response.FranquiciaResponse;
import com.franquicias.api.dto.response.ProductoMayorStockResponse;
import com.franquicias.api.service.FranquiciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/franquicias")
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    public FranquiciaController(FranquiciaService franquiciaService) {
        this.franquiciaService = franquiciaService;
    }
    @PostMapping
    public ResponseEntity<FranquiciaResponse> crear(@Valid @RequestBody FranquiciaRequest request) {
        FranquiciaResponse respuesta = franquiciaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
    @GetMapping
    public ResponseEntity<List<FranquiciaResponse>> listar() {
        return ResponseEntity.ok(franquiciaService.listar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<FranquiciaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(franquiciaService.buscarPorId(id));
    }
    @GetMapping("/{id}/productos-mayor-stock")
    public ResponseEntity<List<ProductoMayorStockResponse>> productosConMayorStock(@PathVariable Long id) {
        return ResponseEntity.ok(franquiciaService.productosConMayorStock(id));
    }
    @PatchMapping("/{id}/nombre")
    public ResponseEntity<FranquiciaResponse> actualizarNombre(
            @PathVariable Long id,
            @Valid @RequestBody NombreRequest request) {
        return ResponseEntity.ok(franquiciaService.actualizarNombre(id, request));
    }
}
