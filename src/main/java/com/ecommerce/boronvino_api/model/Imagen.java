package com.ecommerce.boronvino_api.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "imagenes")
public class Imagen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String urlCloudinary;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    public Imagen(){}

    public Imagen(Long id, String urlCloudinary, Producto producto){
        this.id = id;
        this.urlCloudinary = urlCloudinary;
        this.producto = producto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlCloudinary() {
        return urlCloudinary;
    }

    public void setUrlCloudinary(String urlCloudinary) {
        this.urlCloudinary = urlCloudinary;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
