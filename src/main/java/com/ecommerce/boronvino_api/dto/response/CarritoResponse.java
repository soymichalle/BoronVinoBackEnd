package com.ecommerce.boronvino_api.dto.response;

import java.time.LocalDateTime;

public class CarritoResponse {

    private Long idCarrito;
    private LocalDateTime fechaCreacion;
    private String estado;
    private Long idCliente;
    private String nombreCliente;

    public CarritoResponse() {
    }

    public CarritoResponse(Long idCarrito, LocalDateTime fechaCreacion, String estado,
                           Long idCliente, String nombreCliente) {
        this.idCarrito = idCarrito;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
    }

    public Long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
}
