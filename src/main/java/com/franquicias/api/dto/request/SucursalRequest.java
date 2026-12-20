package com.franquicias.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record SucursalRequest(
        @NotBlank(message = "El nombre de la sucursal es obligatorio")
        String nombre
) {
}
