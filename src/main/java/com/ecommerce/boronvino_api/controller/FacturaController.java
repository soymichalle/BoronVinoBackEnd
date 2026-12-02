package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.model.Factura;
import com.ecommerce.boronvino_api.service.FacturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;


    @GetMapping
    public List<Factura> listarTodas() {
        return facturaService.obtenerTodas();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Factura> buscarPorId(@PathVariable Integer id) {
        return facturaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public Factura crearFactura(@RequestBody Factura factura) {
        return facturaService.guardar(factura);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFactura(@PathVariable Integer id) {
        if (facturaService.obtenerPorId(id).isPresent()) {
            facturaService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
