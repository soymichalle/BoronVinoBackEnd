package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.dto.request.ProveedorRequest;
import com.ecommerce.boronvino_api.exception.RecursoNoEncontradoException;
import com.ecommerce.boronvino_api.model.Proveedor;
import com.ecommerce.boronvino_api.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    public Proveedor buscarPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la forma de pago con id " + id
                ));
    }

    public Proveedor crear(ProveedorRequest request) {
        Proveedor nuevo = request.aEntidad();
        return proveedorRepository.save(nuevo);
    }

    public Proveedor actualizar(Long id, ProveedorRequest request) {
        Proveedor encontrado = buscarPorId(id);

        encontrado.setNombre(request.nombre());
        encontrado.setCorreo_electronico(request.correo_electronico());
        encontrado.setTelefono(request.telefono());
        encontrado.setCiudad(request.ciudad());
        encontrado.setNit(request.nit());

        return proveedorRepository.save(encontrado);
    }

    public void eliminar(Long id) {
        Proveedor encontrado = buscarPorId(id);
        proveedorRepository.delete(encontrado);
    }
}
