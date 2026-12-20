package com.franquicias.api.dto.response;

public record SucursalResponse(
        Long id,
        String nombre,
        Long franquiciaId
) {
}
