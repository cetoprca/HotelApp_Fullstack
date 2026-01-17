package com.cesar.pruebaspringboot.service;

import com.cesar.pruebaspringboot.DTO.HotelDTO;
import com.cesar.pruebaspringboot.model.Hotel;
import com.cesar.pruebaspringboot.repositories.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public void saveHotel(HotelDTO hotelDTO){
        Hotel hotel = new Hotel(hotelDTO.id(), hotelDTO.nombre(), hotelDTO.descripcion(), hotelDTO.categoria(), hotelDTO.piscina(), hotelDTO.localidad());
        hotelRepository.save(hotel);
    }

    public void editHotel(HotelDTO hotelDTO){
        Hotel hotel = new Hotel(hotelDTO.id(), hotelDTO.nombre(), hotelDTO.descripcion(), hotelDTO.categoria(), hotelDTO.piscina(), hotelDTO.localidad());
        hotelRepository.save(hotel);
    }

    public void saveHotels(List<HotelDTO> hotels){
        for (HotelDTO hotelDTO : hotels){
            saveHotel(hotelDTO);
        }
    }

    public List<HotelDTO> findAll(){
        List<HotelDTO> hotels =new ArrayList<>();
        hotelRepository.findAll().forEach(hotel ->
                hotels.add(new HotelDTO(hotel.getId(), hotel.getNombre(), hotel.getDescripcion(), hotel.getCategoria(), hotel.getPiscina(), hotel.getLocalidad()))
                );
        return hotels;
    }

    public Optional<HotelDTO> findbyId(Integer id){
        Optional<Hotel> hotelOptional = hotelRepository.findById(id);
        return hotelOptional.map(hotel -> new HotelDTO(hotel.getId(), hotel.getNombre(), hotel.getDescripcion(), hotel.getCategoria(), hotel.getPiscina(), hotel.getLocalidad()));
    }

    public void deleteHotel(Integer id){
        hotelRepository.deleteById(id);
    }

    public List<HotelDTO> findByLocalidad(String localidad){
        List<HotelDTO> hotelDTOS = new ArrayList<>();
        hotelRepository.findHotelsByLocalidad(localidad).forEach(hotel ->
                hotelDTOS.add(new HotelDTO(hotel.getId(), hotel.getNombre(), hotel.getDescripcion(), hotel.getCategoria(), hotel.getPiscina(), hotel.getLocalidad()))
                );
        return hotelDTOS;
    }

    public List<HotelDTO> findByCategoria(String categoria){
        List<HotelDTO> hotelDTOS = new ArrayList<>();
        hotelRepository.findHotelsByCategoria(categoria).forEach(hotel ->
                hotelDTOS.add(new HotelDTO(hotel.getId(), hotel.getNombre(), hotel.getDescripcion(), hotel.getCategoria(), hotel.getPiscina(), hotel.getLocalidad()))
        );
        return hotelDTOS;
    }

    public List<HotelDTO> findByPiscina(boolean piscina){
        List<HotelDTO> hotelDTOS = new ArrayList<>();
        hotelRepository.findHotelsByPiscina(piscina).forEach(hotel ->
                hotelDTOS.add(new HotelDTO(hotel.getId(), hotel.getNombre(), hotel.getDescripcion(), hotel.getCategoria(), hotel.getPiscina(), hotel.getLocalidad()))
        );
        return hotelDTOS;
    }
}
