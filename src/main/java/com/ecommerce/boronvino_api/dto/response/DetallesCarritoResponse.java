package com.ecommerce.boronvino_api.dto.response;

import java.math.BigDecimal;

public record DetallesCarritoResponse(
        Long id,
        Long carritoId,
        Long productoId,
        Integer cantidad,
        BigDecimal precioUnitario
) {
}