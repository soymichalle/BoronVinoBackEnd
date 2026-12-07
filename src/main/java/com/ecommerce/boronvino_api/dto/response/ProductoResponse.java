package com.ecommerce.boronvino_api.dto.response;

import com.ecommerce.boronvino_api.model.Imagen;
import com.ecommerce.boronvino_api.model.Producto;

import java.util.Collections;
import java.util.List;

public record ProductoResponse(
        Long id,
        String nombre,
        String descripcion,
        double precio,
        Long stock,
        String categoria,
        List<Long> imagenIds
) {
    public static ProductoResponse desde(Producto producto) {
        String nombreCategoria = producto.getCategoria() != null
                ? producto.getCategoria().getNombre() // ajusta el getter según tu clase Categoria
                : null;

        List<Long> idsImagenes = producto.getImagenes() != null
                ? producto.getImagenes().stream().map(Imagen::getId).toList() // ajusta según tu clase Imagen
                : Collections.emptyList();

        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                nombreCategoria,
                idsImagenes
        );
    }
}
