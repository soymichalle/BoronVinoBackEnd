package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {

    List<Carrito> findByCliente_IdCliente(Long idCliente);

    Optional<Carrito> findByCliente_IdClienteAndEstado(Long idCliente, String estado);
}
