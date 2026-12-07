package com.ecommerce.boronvino_api.dto.response;

import com.ecommerce.boronvino_api.model.Proveedor;

public record ProveedorResponse(
        Long id_proveedor,
        String nombre,
        String correo_electronico,
        String telefono,
        String ciudad,
        String nit
) {

    public static ProveedorResponse desde(Proveedor proveedor) {
        return new ProveedorResponse(
                proveedor.getId_proveedor(),
                proveedor.getNombre(),
                proveedor.getCorreo_electronico(),
                proveedor.getTelefono(),
                proveedor.getCiudad(),
                proveedor.getNit()
        );
    }
}
