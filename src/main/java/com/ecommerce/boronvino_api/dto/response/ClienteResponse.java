package com.ecommerce.boronvino_api.dto.response;

import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.model.Permisos;

public record ClienteResponse(
        Long id_cliente,
        String nombre,
        String correo_electronico,
        String numeroTelefono,
        String contrasena,
        Permisos permisos
) {

    public static ClienteResponse desde(Cliente cliente) {
        return new ClienteResponse(
                cliente.getIdCliente(),
                cliente.getNombre(),
                cliente.getCorreoElectronico(),
                cliente.getNumeroTelefono(),
                cliente.getContrasena(),
                cliente.getPermisos()
        );
    }
}
