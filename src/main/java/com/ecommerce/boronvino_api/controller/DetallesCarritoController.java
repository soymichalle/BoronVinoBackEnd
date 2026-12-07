package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.dto.request.DetallesCarritoRequest;
import com.ecommerce.boronvino_api.dto.response.DetallesCarritoResponse;
import com.ecommerce.boronvino_api.service.DetallesCarritoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-carrito")
public class DetallesCarritoController {

    private final DetallesCarritoService detallesCarritoService;

    public DetallesCarritoController(DetallesCarritoService detallesCarritoService) {
        this.detallesCarritoService = detallesCarritoService;
    }

    @GetMapping
    public ResponseEntity<List<DetallesCarritoResponse>> listarTodos() {
        return ResponseEntity.ok(detallesCarritoService.listarTodos());
    }

    @GetMapping("/carrito/{carritoId}")
    public ResponseEntity<List<DetallesCarritoResponse>> listarPorCarrito(@PathVariable Long carritoId) {
        return ResponseEntity.ok(detallesCarritoService.listarPorCarrito(carritoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallesCarritoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(detallesCarritoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<DetallesCarritoResponse> crear(@Valid @RequestBody DetallesCarritoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detallesCarritoService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetallesCarritoResponse> actualizar(@PathVariable Long id,
                                                              @Valid @RequestBody DetallesCarritoRequest request) {
        return ResponseEntity.ok(detallesCarritoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detallesCarritoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}