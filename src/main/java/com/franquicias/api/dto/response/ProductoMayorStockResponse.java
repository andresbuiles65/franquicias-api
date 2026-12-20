package com.franquicias.api.dto.response;

public record ProductoMayorStockResponse(
        Long sucursalId,
        String sucursalNombre,
        Long productoId,
        String productoNombre,
        Integer stock
) {
}
