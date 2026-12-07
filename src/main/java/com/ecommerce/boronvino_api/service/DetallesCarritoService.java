package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.dto.request.DetallesCarritoRequest;
import com.ecommerce.boronvino_api.dto.response.DetallesCarritoResponse;
import com.ecommerce.boronvino_api.exception.RecursoNoEncontradoException;
import com.ecommerce.boronvino_api.model.Carrito;
import com.ecommerce.boronvino_api.model.DetallesCarrito;
import com.ecommerce.boronvino_api.model.Producto;
import com.ecommerce.boronvino_api.repository.CarritoRepository;
import com.ecommerce.boronvino_api.repository.DetallesCarritoRepository;
import com.ecommerce.boronvino_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallesCarritoService {

    private final DetallesCarritoRepository detallesCarritoRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public DetallesCarritoService(DetallesCarritoRepository detallesCarritoRepository,
                                  CarritoRepository carritoRepository,
                                  ProductoRepository productoRepository) {
        this.detallesCarritoRepository = detallesCarritoRepository;
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    public List<DetallesCarritoResponse> listarTodos() {
        return detallesCarritoRepository.findAll()
                .stream()
                .map(this::aResponse)
                .toList();
    }

    public List<DetallesCarritoResponse> listarPorCarrito(Long carritoId) {
        return detallesCarritoRepository.findByCarritoId(carritoId)
                .stream()
                .map(this::aResponse)
                .toList();
    }

    public DetallesCarritoResponse obtenerPorId(Long id) {
        DetallesCarrito detalle = detallesCarritoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Detalle de carrito no encontrado con id: " + id));
        return aResponse(detalle);
    }

    public DetallesCarritoResponse crear(DetallesCarritoRequest request) {
        Carrito carrito = carritoRepository.findById(request.carritoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Carrito no encontrado con id: " + request.carritoId()));

        Producto producto = productoRepository.findById(request.productoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + request.productoId()));

        DetallesCarrito detalle = new DetallesCarrito(
                carrito,
                producto,
                request.cantidad(),
                request.precioUnitario()
        );

        DetallesCarrito guardado = detallesCarritoRepository.save(detalle);
        return aResponse(guardado);
    }

    public DetallesCarritoResponse actualizar(Long id, DetallesCarritoRequest request) {
        DetallesCarrito detalle = detallesCarritoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Detalle de carrito no encontrado con id: " + id));

        Carrito carrito = carritoRepository.findById(request.carritoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Carrito no encontrado con id: " + request.carritoId()));

        Producto producto = productoRepository.findById(request.productoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + request.productoId()));

        detalle.setCarrito(carrito);
        detalle.setProducto(producto);
        detalle.setCantidad(request.cantidad());
        detalle.setPrecioUnitario(request.precioUnitario());

        DetallesCarrito actualizado = detallesCarritoRepository.save(detalle);
        return aResponse(actualizado);
    }

    public void eliminar(Long id) {
        if (!detallesCarritoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Detalle de carrito no encontrado con id: " + id);
        }
        detallesCarritoRepository.deleteById(id);
    }

    private DetallesCarritoResponse aResponse(DetallesCarrito detalle) {
        return new DetallesCarritoResponse(
                detalle.getId(),
                detalle.getCarrito().getIdCarrito(),
                detalle.getProducto().getId(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario()
        );
    }
}