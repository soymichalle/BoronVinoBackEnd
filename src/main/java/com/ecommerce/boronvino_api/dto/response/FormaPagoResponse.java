package com.ecommerce.boronvino_api.dto.response;

import com.ecommerce.boronvino_api.model.FormaPago;

public record FormaPagoResponse(
        Long id_proveedor,
        String nombre
) {

    public static FormaPagoResponse desde(FormaPago formaPago) {
        return new FormaPagoResponse(
                formaPago.getId_forma_de_pago(),
                formaPago.getNombre()
        );
    }
}
