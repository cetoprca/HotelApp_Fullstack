package com.cesar.pruebaspringboot.model;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
@Table(name = "Habitacion")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column(name = "tamaño")
    int tamaño;
    @Column(name = "precio")
    double precio;
    @Column(name = "desayunoIncluido")
    boolean desayunoIncluido;
    @Column(name = "ocupada")
    boolean ocupada;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel")
    Hotel hotel;

    public Habitacion() {
    }

    public Habitacion(int id, int tamaño, double precio, boolean desayunoIncluido, boolean ocupada, Hotel hotel) {
        this.id = id;
        this.tamaño = tamaño;
        this.precio = precio;
        this.desayunoIncluido = desayunoIncluido;
        this.ocupada = ocupada;
        this.hotel = hotel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isDesayunoIncluido() {
        return desayunoIncluido;
    }

    public void setDesayunoIncluido(boolean desayunoIncluido) {
        this.desayunoIncluido = desayunoIncluido;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    public Hotel getHotel_id() {
        return hotel;
    }

    public void setHotel_id(Hotel hotel_id) {
        this.hotel = hotel_id;
    }

    @Override
    public String toString() {
        return "Habitacion{" +
                "id=" + id +
                ", tamaño=" + tamaño +
                ", precio=" + precio +
                ", desayunoIncluido=" + desayunoIncluido +
                ", ocupada=" + ocupada +
                '}';
    }
}
