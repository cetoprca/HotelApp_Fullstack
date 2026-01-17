package com.cesar.pruebaspringboot.service;

import com.cesar.pruebaspringboot.DTO.HabitacionDTO;
import com.cesar.pruebaspringboot.model.Habitacion;
import com.cesar.pruebaspringboot.model.Hotel;
import com.cesar.pruebaspringboot.repositories.HabitacionRepository;
import com.cesar.pruebaspringboot.repositories.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HabitacionService {
    private final HabitacionRepository habitacionRepository;
    private final HotelRepository hotelRepository;

    public HabitacionService(HabitacionRepository habitacionRepository, HotelRepository hotelRepository) {
        this.habitacionRepository = habitacionRepository;
        this.hotelRepository = hotelRepository;
    }

    public void saveHabitacion(HabitacionDTO habitacionDTO){
        Optional<Hotel> hotel = hotelRepository.findById(habitacionDTO.hotel());
        if (hotel.isPresent()){
            Habitacion habitacion = new Habitacion(habitacionDTO.id(), habitacionDTO.tamaño(), habitacionDTO.precio(), habitacionDTO.desayunoIncluido(), habitacionDTO.ocupada(), hotel.get());
            habitacionRepository.save(habitacion);
        }else{
            throw new RuntimeException("No existe ese hotel");
        }
    }

    public void editHabitacion(HabitacionDTO habitacionDTO){
        Optional<Hotel> hotel = hotelRepository.findById(habitacionDTO.hotel());
        if (hotel.isPresent()){
            Habitacion habitacion = new Habitacion(habitacionDTO.id(), habitacionDTO.tamaño(), habitacionDTO.precio(), habitacionDTO.desayunoIncluido(), habitacionDTO.ocupada(), hotel.get());
            habitacionRepository.save(habitacion);
        }else{
            throw new RuntimeException("No existe ese hotel");
        }
    }

    public void setHabitacionOcupada(HabitacionDTO habitacionDTO){
        Optional<Hotel> hotel = hotelRepository.findById(habitacionDTO.hotel());
        if (hotel.isPresent()){
            Habitacion habitacion = new Habitacion(habitacionDTO.id(), habitacionDTO.tamaño(), habitacionDTO.precio(), habitacionDTO.desayunoIncluido(), true, hotel.get());
            habitacionRepository.save(habitacion);
        }else{
            throw new RuntimeException("No existe ese hotel");
        }
    }

    public void saveHabitaciones(List<HabitacionDTO> habitacionDTOS){
        for (HabitacionDTO habitacionDTO : habitacionDTOS){
            saveHabitacion(habitacionDTO);
        }
    }

    public List<HabitacionDTO> findAll(){
        List<HabitacionDTO> habitacionDTOS =new ArrayList<>();
        habitacionRepository.findAll().forEach(habitacion ->
                habitacionDTOS.add(new HabitacionDTO(habitacion.getId(), habitacion.getTamaño(), habitacion.getPrecio(), habitacion.isDesayunoIncluido(), habitacion.isOcupada(), habitacion.getHotel_id().getId()))
        );
        return habitacionDTOS;
    }

    public Optional<HabitacionDTO> findById(Integer id){
        Optional<Habitacion> habitacionOptional = habitacionRepository.findById(id);
        return habitacionOptional.map(habitacion -> new HabitacionDTO(habitacion.getId(), habitacion.getTamaño(), habitacion.getPrecio(), habitacion.isDesayunoIncluido(), habitacion.isOcupada(), habitacion.getHotel_id().getId()));
    }

    public void deleteHabitacion(Integer id){
        habitacionRepository.deleteById(id);
    }

    public List<HabitacionDTO> findByHotelId(int hotelid){
        List<HabitacionDTO> habitacionDTOS = new ArrayList<>();

        habitacionRepository.findHabitacionsByHotel_id(hotelid).forEach(habitacion -> habitacionDTOS.add(new HabitacionDTO(habitacion.getId(), habitacion.getTamaño(), habitacion.getPrecio(), habitacion.isDesayunoIncluido(), habitacion.isOcupada(), habitacion.getHotel_id().getId())));

        return habitacionDTOS;
    }
}
