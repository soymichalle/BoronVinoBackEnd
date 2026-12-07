package com.ecommerce.boronvino_api.dto.request;

import com.ecommerce.boronvino_api.model.Proveedor;
import jakarta.validation.constraints.*;

public record ProveedorRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String nombre,

        @Email(message = "El correo electrónico debe tener un formato válido")
        @Size(max = 100, message = "El correo no puede superar los 100 caracteres")
        String correo_electronico,

        @Size(max = 20, message = "El teléfono no puede superar los 10 caracteres")
        String telefono,

        @Size(max = 100, message = "La ciudad no puede superar los 100 caracteres")
        String ciudad,

        @Size(max = 40, message = "El NIT no puede superar los 40 caracteres")
        String nit

) {
    public Proveedor aEntidad() {
        Proveedor proveedor = new Proveedor();
            proveedor.setNombre(nombre);
            proveedor.setCorreo_electronico(correo_electronico);
            proveedor.setTelefono(telefono);
            proveedor.setCiudad(ciudad);
            proveedor.setNit(nit);
        return proveedor;
    }
}