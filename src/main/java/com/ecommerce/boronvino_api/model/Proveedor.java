package com.ecommerce.boronvino_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_proveedor;
    private String nombre;
    private String correo_electronico;
    private String telefono;
    private String ciudad;
    private String nit;

    // @OneToMany(mappedBy = "productos")
    // private List<Producto> productos = new ArrayList<>();

    public Proveedor() {
    }

    public Long getId_proveedor() {
        return id_proveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getNit() {
        return nit;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
}
