package com.cesar.pruebaspringboot.controllers;

import com.cesar.pruebaspringboot.DTO.HotelDTO;
import com.cesar.pruebaspringboot.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/hotel")
@Tag(name = "Hoteles", description = "Catalogo de hoteles")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping
    @Operation(summary = "ListHotels", description = "Obtiene una lista de todos los hoteles")
    public List<HotelDTO> getAll(){
        try {
            return hotelService.findAll();
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @GetMapping("/search/")
    @Operation(summary = "SearchHotel", description = "Buscar hoteles con los datos especificados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de hoteles obtenida correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron hoteles"),
    })
    public List<HotelDTO> searchHotel(
            @RequestParam
            @Parameter(description = "Localidad del hotel", example = "Barcelona") String localidad,
            @Parameter(description = "Categoria del hotel", example = "5*") String categoria,
            @Parameter(description = "Piscina") Boolean piscina
    ){
        try {
            Set<HotelDTO> hotelDTOS = new HashSet<>();

            if (localidad != null){
                hotelDTOS.addAll(hotelService.findByLocalidad(localidad));
            }

            if (categoria != null){
                hotelDTOS.addAll(hotelService.findByCategoria(categoria));
            }

            if (piscina != null){
                hotelDTOS.addAll(hotelService.findByPiscina(piscina));
            }

            return hotelDTOS.stream().toList();

        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }

    }


    @PutMapping("/save")
    @Operation(summary = "SaveHotel", description = "Guarda un hotel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel guardado con exito"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    public void saveHotel(@RequestBody @Parameter(description = "Hotel") HotelDTO hotelDTO){
        try {
            hotelService.saveHotel(hotelDTO);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @PutMapping("/saveAll")
    @Operation(summary = "SaveHotels", description = "Guarda varios hoteles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel guardado con exito"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    public void saveAllHotel(@RequestBody @Parameter(description = "Hotel") List<HotelDTO> hotelDTOS){
        try {
            hotelService.saveHotels(hotelDTOS);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @PatchMapping("/edit")
    @Operation(summary = "EditHotel", description = "Guarda un hotel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel guardado con exito"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "Hotel no encontrado")
    })
    public void editHotel(@RequestBody @Parameter(description = "Hotel") HotelDTO hotelDTO){
        try {
            hotelService.editHotel(hotelDTO);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "DeleteHotelById", description = "Guarda un hotel")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hotel guardado con exito"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    })
    public void deleteHotel(@PathVariable @Parameter(description = "Hotel") Integer id){
        try {
            hotelService.deleteHotel(id);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }
}
