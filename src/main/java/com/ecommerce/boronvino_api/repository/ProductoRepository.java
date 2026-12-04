package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.Producto;
import io.micrometer.common.lang.internal.Contract;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository <Producto, Long> {

    List<Producto> buscarTodos();

    Optional<Producto> buscarPorId(Long id);

    Producto guardar(Producto producto);

    List<com.ecommerce.boronvino_api.model.Producto> findAll();

    Optional<com.ecommerce.boronvino_api.model.Producto> findById(java.lang.Long id);

    com.ecommerce.boronvino_api.model.Producto save(com.ecommerce.boronvino_api.model.Producto nuevo);

    boolean existsById(java.lang.Long id);

    void deleteById(java.lang.Long id);

}
