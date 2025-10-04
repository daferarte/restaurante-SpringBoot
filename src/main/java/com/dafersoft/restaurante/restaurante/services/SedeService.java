package com.dafersoft.restaurante.restaurante.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dafersoft.restaurante.restaurante.dtos.SedeRequestDTO;
import com.dafersoft.restaurante.restaurante.dtos.SedeResponseDTO;
import com.dafersoft.restaurante.restaurante.entities.Sedes;
import com.dafersoft.restaurante.restaurante.exceptions.ResourceNotFoundException;
import com.dafersoft.restaurante.restaurante.repositories.SedeRepository;

@Service
public class SedeService {
    
    private final SedeRepository sedeRepository;

    public SedeService(SedeRepository sedeRepository){
        this.sedeRepository = sedeRepository;
    }

    public SedeResponseDTO CrearSede(SedeRequestDTO sedeRequestDTO){
        // 1. convertir el dto de entrada a una entidad sede
        Sedes nuevaSede = new Sedes();
        nuevaSede.setNombreSede(sedeRequestDTO.getNombreSede());
        nuevaSede.setDireccion(sedeRequestDTO.getDireccion());
        nuevaSede.setTelefono(sedeRequestDTO.getTelefono());

        // 2. guardar la nueva entidad en la base de datos
        Sedes sedeGuardada = sedeRepository.save(nuevaSede);

        // 3. Convertir la entidad guardada a DTO de respuesta
        return convertirADTO(sedeGuardada);
    }

    //Metodo para obtener las sedes
    public List<SedeResponseDTO> ObtenerTodasLasSedes(){
        // 1.Obtenemos la lista de todas las entidades
        List<Sedes> sedes = sedeRepository.findAll();

        // 2. Convertimos cada entidad a su DTO correcpondiente
        return sedes.stream()
                    .map(this::convertirADTO)
                    .collect(Collectors.toList());
    }

    // metodo privado para reutilizar la conversion
    private SedeResponseDTO convertirADTO(Sedes sedes){
        SedeResponseDTO dto = new SedeResponseDTO();
        dto.setId(sedes.getId());
        dto.setNombreSede(sedes.getNombreSede());
        dto.setDireccion(sedes.getDireccion());
        dto.setTelefono(sedes.getTelefono());

        return dto;
    }

    // metodo para obtener sede por id
    public SedeResponseDTO ObtenerSedePorId(Integer id){
        // 1. Buscar la sede por id. findbyid devuelve un optional
        Sedes sede = sedeRepository.findById(id)
                // 2. si no lo encuentra, lanza nuestra excepcion personalizada.
                .orElseThrow(()->new ResourceNotFoundException("Sede no encontrada con el ID: "+id));

        // 3. si la encuentra, la convierte a DTO y la devuelve
        return convertirADTO(sede);
    }

    // metodo para editar sede
    public SedeResponseDTO ActualizarSede(Integer id, SedeRequestDTO sedeRequestDTO){
        // 1. Primero, buscar si la sede que se quiere actualizar existe

        Sedes sedeExistente = sedeRepository.findById(id)
        .orElseThrow(()->new ResourceNotFoundException("Sede no encontrada con el ID: "+id));

        // 2. si existe, actualizar sus datos con los DTO.
        sedeExistente.setNombreSede(sedeRequestDTO.getNombreSede());
        sedeExistente.setDireccion(sedeRequestDTO.getDireccion());
        sedeExistente.setTelefono(sedeRequestDTO.getTelefono());

        // 3. guardar la entidad actualizada en la base de datos
        Sedes sedeActualizada = sedeRepository.save(sedeExistente);

        // 4. Convertir a DTO y devolver el resultado
        return convertirADTO(sedeActualizada);
    }

    // metodo para eliminar sede
    public void EliminarSede(Integer id){
        // 1. verificamos que la sede exista antes de borrarla
        if (!sedeRepository.existsById(id)){
            throw new ResourceNotFoundException("No se puede eliminar. Sede no encontrada con ID: "+id);
        }
        // 2. si existe, la eliminamos
        sedeRepository.deleteById(id);
    }


}
