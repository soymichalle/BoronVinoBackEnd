package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.dto.request.CarritoRequest;
import com.ecommerce.boronvino_api.dto.response.CarritoResponse;
import com.ecommerce.boronvino_api.model.Carrito;
import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.repository.CarritoRepository;
import com.ecommerce.boronvino_api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ClienteRepository clienteRepository;

    public CarritoService(CarritoRepository carritoRepository,
                          ClienteRepository clienteRepository) {
        this.carritoRepository = carritoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public CarritoResponse crearCarrito(CarritoRequest request) {
        Cliente cliente = clienteRepository.findById(request.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + request.getIdCliente()));

        Carrito carrito = new Carrito();
        carrito.setCliente(cliente);
        carrito.setFechaCreacion(LocalDateTime.now());
        carrito.setEstado(
                (request.getEstado() == null || request.getEstado().isBlank())
                        ? "ACTIVO"
                        : request.getEstado().trim().toUpperCase()
        );

        Carrito guardado = carritoRepository.save(carrito);
        return mapearAResponse(guardado);
    }

    @Transactional(readOnly = true)
    public List<CarritoResponse> listarCarritos() {
        return carritoRepository.findAll()
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CarritoResponse obtenerPorId(Long idCarrito) {
        Carrito carrito = carritoRepository.findById(idCarrito)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado con id: " + idCarrito));
        return mapearAResponse(carrito);
    }

    @Transactional
    public CarritoResponse actualizarEstado(Long idCarrito, String nuevoEstado) {
        Carrito carrito = carritoRepository.findById(idCarrito)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado con id: " + idCarrito));
        carrito.setEstado(nuevoEstado.trim().toUpperCase());
        return mapearAResponse(carritoRepository.save(carrito));
    }

    @Transactional
    public void eliminarCarrito(Long idCarrito) {
        if (!carritoRepository.existsById(idCarrito)) {
            throw new RuntimeException("Carrito no encontrado con id: " + idCarrito);
        }
        carritoRepository.deleteById(idCarrito);
    }

    private CarritoResponse mapearAResponse(Carrito carrito) {
        Long idCliente = carrito.getCliente() != null ? carrito.getCliente().getIdCliente() : null;
        String nombreCliente = carrito.getCliente() != null ? carrito.getCliente().getNombre() : null;

        return new CarritoResponse(
                carrito.getIdCarrito(),
                carrito.getFechaCreacion(),
                carrito.getEstado(),
                idCliente,
                nombreCliente
        );
    }
}

