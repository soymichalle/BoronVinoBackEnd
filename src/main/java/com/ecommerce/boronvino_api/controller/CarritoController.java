package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.dto.request.CarritoRequest;
import com.ecommerce.boronvino_api.dto.response.CarritoResponse;
import com.ecommerce.boronvino_api.service.CarritoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
@Tag(name = "Carritos", description = "Gestión de carritos de compra")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @PostMapping
    @Operation(summary = "Crea un carrito para un cliente")
    public ResponseEntity<CarritoResponse> crearCarrito(@RequestBody CarritoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carritoService.crearCarrito(request));
    }

    @GetMapping
    @Operation(summary = "Lista todos los carritos")
    public ResponseEntity<List<CarritoResponse>> listarCarritos() {
        return ResponseEntity.ok(carritoService.listarCarritos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtiene un carrito por su ID")
    public ResponseEntity<CarritoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(carritoService.obtenerPorId(id));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Actualiza el estado de un carrito")
    public ResponseEntity<CarritoResponse> actualizarEstado(@PathVariable Long id,
                                                            @RequestParam String estado) {
        return ResponseEntity.ok(carritoService.actualizarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un carrito por su ID")
    public ResponseEntity<Void> eliminarCarrito(@PathVariable Long id) {
        carritoService.eliminarCarrito(id);
        return ResponseEntity.noContent().build();
    }
}
