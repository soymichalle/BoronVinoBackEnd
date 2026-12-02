package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.model.Proveedor;
import com.ecommerce.boronvino_api.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    public Optional<Proveedor> buscarPorId(Long id) {
        return proveedorRepository.findById(id);
    }

    public Optional<Proveedor> crear(ProveerdorRequest request) {
        Proveedor nuevo = request.aEntidad();
        return Optional.of(proveedorRepository.save(nuevo));
    }

    public Optional<Producto> actualizar(Long id, ProductoRequest request) {
        Optional<Producto> encontrado = productoRepository.findById(id);
        Optional<Categoria> categoria = categoriaRepository.findById(request.categoriaId());
        if (encontrado.isEmpty() || categoria.isEmpty()) {
            return Optional.empty();
        }
        Producto producto = encontrado.get();
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCategoria(categoria.get());
        return Optional.of(productoRepository.save(producto));
    }

    public boolean eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }
        productoRepository.deleteById(id);
        return true;
    }
}
