package com.cesar.pruebaspringboot.repositories;

import com.cesar.pruebaspringboot.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Integer> {
    List<Habitacion> findHabitacionsByTamaño(int tamaño);

    List<Habitacion> findHabitacionsByPrecio(double precioMin, double precioMax);

    List<Habitacion> findHabitacionsByHotel_id(int hotelId);
}
