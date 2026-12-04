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

    // @OneToMany(mappedBy = "factura")
    // private List<factura> facturas = new ArrayList<>();

    public Long getId_forma_de_pago() {
        return id_forma_de_pago;
    }

    public String getNombre() {
        return nombre;
    }

}
