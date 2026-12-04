package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.exception.RecursoNoEncontradoException;
import com.ecommerce.boronvino_api.model.FormaPago;
import com.ecommerce.boronvino_api.repository.FormaPagoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class FormaPagoService {

    private final FormaPagoRepository formapagoRepository;

    public FormaPagoService(FormaPagoRepository formapagoRepository) {
        this.formapagoRepository = formapagoRepository;
    }

    public List<FormaPago> listar() {
        return formapagoRepository.findAll();
    }

    public FormaPago buscarPorId(Long id) {
        return formapagoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el plan con id " + id
                ));
    }
}
