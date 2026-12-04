package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.dto.response.FormaPagoResponse;
import com.ecommerce.boronvino_api.model.FormaPago;
import com.ecommerce.boronvino_api.service.FormaPagoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formapago")
public class FormaPagoController {

    private final FormaPagoService formaPagoService;

    public FormaPagoController(FormaPagoService formaPagoService) {
        this.formaPagoService = formaPagoService;
    }

    @GetMapping
    public List<FormaPagoResponse> listar() {
        return formaPagoService.listar()
                .stream()
                .map(FormaPagoResponse::desde)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormaPagoResponse> buscarPorId(@PathVariable Long id) {
        FormaPago formaPago = formaPagoService.buscarPorId(id);
        return ResponseEntity.ok(FormaPagoResponse.desde(formaPago));
    }
}
