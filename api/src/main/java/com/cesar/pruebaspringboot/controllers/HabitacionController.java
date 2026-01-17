package com.cesar.pruebaspringboot.controllers;

import com.cesar.pruebaspringboot.DTO.HabitacionDTO;
import com.cesar.pruebaspringboot.service.HabitacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/habitacion")
@Tag(name = "Habitaciones", description = "Catalogo de habitaciones")
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping
    @Operation(summary = "GetAllHabitacion", description = "Obtiene una lista de todas las habitaciones")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitacion guardada correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public List<HabitacionDTO> getAll(){
        try {
            return habitacionService.findAll();
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @GetMapping("/id/{id}")
    @Operation(summary = "GetHabitacionById", description = "Obtiene una habitacion por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitacion obtenida correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public Optional<HabitacionDTO> getById(@PathVariable @Parameter(description = "ID de la habitacion", example = "1") Integer id){
        try {
            return habitacionService.findById(id);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @PutMapping("/save")
    @Operation(summary = "SaveHabitacion", description = "Guarda una habitacion")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitacion guardada correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public void saveOne(
            @RequestBody @Parameter(description = "JSON de la habitacion") HabitacionDTO habitacionDTO){
        try {
            habitacionService.saveHabitacion(habitacionDTO);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @PutMapping("/saveMany")
    @Operation(summary = "SaveHabitacions", description = "Guarda una lista de habitaciones")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitaciones guardadas correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public void saveMany(@RequestBody @Parameter(description = "ID de la habitacion", example = "1") List<HabitacionDTO> habitacionDTO){
        try {
            habitacionService.saveHabitaciones(habitacionDTO);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error al obtener la lista de hoteles", e);
        }
    }

    @PatchMapping("/setOcupada/")
    @Operation(summary = "SetHabitacionOcupada", description = "Señala una habitacion como ocupada")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitacion actualizada correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontro la habitacion")
    })
    public void setOcupada(@RequestParam @Parameter(description = "ID de habitacion", example = "1") Integer habitacion_id){
        try {

            Optional<HabitacionDTO> optionalHabitacionDTO = habitacionService.findById(habitacion_id);

            HabitacionDTO habitacionDTO = null;

            if (optionalHabitacionDTO.isPresent()){
                habitacionDTO = optionalHabitacionDTO.get();
            }

            habitacionService.setHabitacionOcupada(habitacionDTO);

        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error en la peticion", e);
        }
    }

    @DeleteMapping("/delete/{habitacion_id}")
    @Operation(summary = "DeleteHabitacionById", description = "Elimina una habitacion por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Habitacion eliminada correctamente"),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public void delete(@PathVariable @Parameter(description = "ID de habitacion", required = true, example = "1") Integer habitacion_id){
        habitacionService.deleteHabitacion(habitacion_id);
    }

    @GetMapping("/search/")
    @Operation(summary = "SearchHabitacion", description = "Obtiene una lista de todas las habitaciones que coincidan")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de habitaciones obtenida correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                    [
                                    {"id":1, "localidad":"Barcelona","categoria":"5*","piscina":true}
                                    ]
                                    """
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Solicitud incorrecta"),
            @ApiResponse(responseCode = "404", description = "No se encontraron habitaciones"),
    })
    public List<HabitacionDTO> searchFiltered(
            @RequestParam
            @Parameter(description = "ID de hotel", required = true, example = "1") Integer hotel_id,
            @Parameter(description = "Minimum price", example = "0") double min_price,
            @Parameter(description = "Maximum price", example = "0") double max_price,
            @Parameter(description = "Tamaño", example = "0") int tamaño)
    {
        List<HabitacionDTO> habitacionDTOS = habitacionService.findByHotelId(hotel_id);

        habitacionDTOS = habitacionDTOS.stream().filter(habitacionDTO -> !habitacionDTO.ocupada()).toList();

        if (max_price > min_price) {
            habitacionDTOS = habitacionDTOS.stream().filter(habitacionDTO -> habitacionDTO.precio() <= max_price && habitacionDTO.precio() >= min_price).toList();
        }

        if (tamaño > 0){
            habitacionDTOS = habitacionDTOS.stream().filter(habitacionDTO -> habitacionDTO.tamaño() >= tamaño).toList();
        }

        return habitacionDTOS;
    }

}
