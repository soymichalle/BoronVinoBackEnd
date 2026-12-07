package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.DetallesCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallesCarritoRepository extends JpaRepository<DetallesCarrito, Long> {

    @Query("SELECT d FROM DetallesCarrito d WHERE d.carrito.idCarrito = :carritoId")
    List<DetallesCarrito> findByCarritoId(@Param("carritoId") Long carritoId);
}