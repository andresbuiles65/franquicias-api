package com.franquicias.api.controller;

import com.franquicias.api.dto.request.NombreRequest;
import com.franquicias.api.dto.request.SucursalRequest;
import com.franquicias.api.dto.response.SucursalResponse;
import com.franquicias.api.service.SucursalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SucursalController {
    private final SucursalService sucursalService;

    public SucursalController(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    public ResponseEntity<SucursalResponse> crear(
            @PathVariable Long franquiciaId,
            @Valid @RequestBody SucursalRequest request) {
        SucursalResponse respuesta = sucursalService.crear(franquiciaId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/franquicias/{franquiciaId}/sucursales")
    public ResponseEntity<List<SucursalResponse>> listarPorFranquicia(@PathVariable Long franquiciaId) {
        return ResponseEntity.ok(sucursalService.listarPorFranquicia(franquiciaId));
    }
    @GetMapping("/sucursales/{id}")
    public ResponseEntity<SucursalResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sucursalService.buscarPorId(id));
    }
    @PatchMapping("/sucursales/{id}/nombre")
    public ResponseEntity<SucursalResponse> actualizarNombre(
            @PathVariable Long id,
            @Valid @RequestBody NombreRequest request) {
        return ResponseEntity.ok(sucursalService.actualizarNombre(id, request));
    }

}
