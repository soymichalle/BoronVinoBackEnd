package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}