package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.DetallesCarrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetallesCarritoRepository extends JpaRepository<DetallesCarrito, Long> {
    List<DetallesCarrito> findByCarritoId(Long carritoId);
}