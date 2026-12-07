package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.model.Categoria;
import com.ecommerce.boronvino_api.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias") // URL base
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;


    @GetMapping
    public List<Categoria> listarTodas() {
        return categoriaService.obtenerTodas();
    }


    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable Integer id) {

        return categoriaService.obtenerPorId(id).orElse(null);
    }


    @PostMapping
    public Categoria crearCategoria(@RequestBody Categoria categoria) {
        return categoriaService.guardar(categoria);
    }


    @PutMapping("/{id}")
    public Categoria actualizarCategoria(@PathVariable Integer id, @RequestBody Categoria categoriaDetalles) {

        Optional<Categoria> categoriaExistente = categoriaService.obtenerPorId(id);

        if (categoriaExistente.isPresent()) {

            Categoria categoria = categoriaExistente.get();
            categoria.setNombre(categoriaDetalles.getNombre());
            return categoriaService.guardar(categoria);
        }

        return null;
    }
    @DeleteMapping("/{id}")
    public void eliminarCategoria(@PathVariable Integer id) {
        categoriaService.eliminar(id);
    }
}
