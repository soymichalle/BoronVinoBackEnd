package com.ecommerce.boronvino_api.repository;

import com.ecommerce.boronvino_api.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {

}
