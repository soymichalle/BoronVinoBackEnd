package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.dto.request.ProveedorRequest;
import com.ecommerce.boronvino_api.dto.response.ProveedorResponse;
import com.ecommerce.boronvino_api.model.Proveedor;
import com.ecommerce.boronvino_api.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorController {

    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<ProveedorResponse> listar() {
        return proveedorService.listar()
                .stream()
                .map(ProveedorResponse::desde)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponse> buscarPorId(@PathVariable Long id) {
        Proveedor proveedor = proveedorService.buscarPorId(id);
        return ResponseEntity.ok(ProveedorResponse.desde(proveedor));
    }

    @PostMapping
    public ResponseEntity<ProveedorResponse> crear(@Valid @RequestBody ProveedorRequest request) {
        Proveedor creado = proveedorService.crear(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProveedorResponse.desde(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponse> actualizar(@PathVariable Long id, @Valid @RequestBody ProveedorRequest request) {
        Proveedor actualizado = proveedorService.actualizar(id, request);

        return ResponseEntity.ok(ProveedorResponse.desde(actualizado));
    }
}
