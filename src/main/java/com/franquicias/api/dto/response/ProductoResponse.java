package com.franquicias.api.dto.response;

public record ProductoResponse(
        Long id,
        String nombre,
        Integer stock,
        Long sucursalId
) {
}
