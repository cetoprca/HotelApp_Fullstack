package com.cesar.pruebaspringboot.repositories;

import com.cesar.pruebaspringboot.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {
    List<Hotel> findHotelsByLocalidad(String localidad);

    List<Hotel> findHotelsByCategoria(String categoria);

    List<Hotel> findHotelsByPiscina(boolean piscina);


}
