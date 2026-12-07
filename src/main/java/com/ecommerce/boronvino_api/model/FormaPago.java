package com.ecommerce.boronvino_api.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "forma_de_pago")
public class FormaPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_forma_de_pago;
    private String nombre;

    @OneToMany(mappedBy = "formaPago")
    private List<Factura> facturas = new ArrayList<>();

    public Long getId_forma_de_pago() {
        return id_forma_de_pago;
    }

    public void setId_forma_de_pago(Long id_forma_de_pago) {
        this.id_forma_de_pago = id_forma_de_pago;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Factura> getFacturas() {
        return facturas;
    }

    public void setFacturas(List<Factura> facturas) {
        this.facturas = facturas;
    }

}