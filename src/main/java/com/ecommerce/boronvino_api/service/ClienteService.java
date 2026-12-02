package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes;
    }

    public Cliente buscarCliente (Long id){
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró un cliente con el ID: " + id));


    }

    public Cliente registrarCliente(Cliente cliente) {
        if (clienteRepository.existsByCorreoElectronico(cliente.getCorreoElectronico())) {
            throw new IllegalArgumentException("Ya existe un cliente registrado con el correo: " + cliente.getCorreoElectronico());
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        Cliente clienteExistente = buscarCliente(id);

        clienteExistente.setNombre(clienteActualizado.getNombre());
        clienteExistente.setCorreoElectronico(clienteActualizado.getCorreoElectronico());
        clienteExistente.setNumeroTelefono(clienteActualizado.getNumeroTelefono());
        clienteExistente.setContrasena(clienteActualizado.getContrasena());
        clienteExistente.setPermisos(clienteActualizado.getPermisos());

        return clienteRepository.save(clienteExistente);
    }



    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("No se encontró un cliente con el ID: " + id);
        }
        clienteRepository.deleteById(id);
    }



}
