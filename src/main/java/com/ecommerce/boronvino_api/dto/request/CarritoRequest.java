package com.ecommerce.boronvino_api.dto.request;

public class CarritoRequest {

    private Long idCliente;
    private String estado;

    public CarritoRequest() {
    }

    public CarritoRequest(Long idCliente, String estado) {
        this.idCliente = idCliente;
        this.estado = estado;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
