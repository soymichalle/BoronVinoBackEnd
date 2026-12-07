package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.model.Factura;
import com.ecommerce.boronvino_api.service.FacturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public Factura buscarPorId(@PathVariable Integer id) {

        return facturaService.obtenerPorId(id).orElse(null);
    }

    @PostMapping
    public Factura crearFactura(@RequestBody Factura factura) {
        return facturaService.guardar(factura);
    }


    @PutMapping("/{id}")
    public Factura actualizarFactura(@PathVariable Integer id, @RequestBody Factura facturaDetalles) {
        Optional<Factura> facturaExistente = facturaService.obtenerPorId(id);

        if (facturaExistente.isPresent()) {
            Factura factura = facturaExistente.get();

            factura.setDescripcion(facturaDetalles.getDescripcion());
            factura.setCantidad(facturaDetalles.getCantidad());
            factura.setValorTotal(facturaDetalles.getValorTotal());
            factura.setFecha(facturaDetalles.getFecha());


            return facturaService.guardar(factura);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminarFactura(@PathVariable Integer id) {
        facturaService.eliminar(id);
    }
}