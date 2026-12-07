package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.model.Factura;
import com.ecommerce.boronvino_api.repository.FacturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacturaService {

    @Autowired
    private FacturaRepository facturaRepository;


    public List<Factura> obtenerTodas() {
        return facturaRepository.findAll();
    }


    public Optional<Factura> obtenerPorId(Integer id) {
        return facturaRepository.findById(id);
    }

    public Factura guardar(Factura factura) {

        if (factura.getFecha() == null) {
            factura.setFecha(java.time.LocalDateTime.now());
        }
        return facturaRepository.save(factura);
    }


    public void eliminar(Integer id) {
        facturaRepository.deleteById(id);
    }
}
