package com.dafersoft.restaurante.restaurante.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dafersoft.restaurante.restaurante.dtos.cliente.ClienteRequestDTO;
import com.dafersoft.restaurante.restaurante.dtos.cliente.ClienteResponseDTO;
import com.dafersoft.restaurante.restaurante.entities.Cliente;
import com.dafersoft.restaurante.restaurante.entities.TipoDescuento;
import com.dafersoft.restaurante.restaurante.exceptions.ResourceNotFoundException;
import com.dafersoft.restaurante.restaurante.repositories.ClienteRepository;
import com.dafersoft.restaurante.restaurante.repositories.TipoDescuentoRespository;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final TipoDescuentoRespository tipoDescuentoRespository;

    public ClienteService(ClienteRepository clienteRepository, TipoDescuentoRespository tipoDescuentoRespository){
        this.tipoDescuentoRespository=tipoDescuentoRespository;
        this.clienteRepository=clienteRepository;
    }

    public ClienteResponseDTO CrearCliente(ClienteRequestDTO clienteRequestDTO){
        // 1. buscar la entidad relacionada (tipo de descuento)
        TipoDescuento tipoDescuento = tipoDescuentoRespository.findById(clienteRequestDTO.getId_tipo_descuento())
        .orElseThrow(()-> new ResourceNotFoundException("Tipo de descuento no encontrado con el ID: "+ clienteRequestDTO.getId_tipo_descuento()));

        // 2. Mapea el DTo a la entidad cliente 
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(clienteRequestDTO.getNombre());
        nuevoCliente.setApellido(clienteRequestDTO.getApellido());
        nuevoCliente.setDocumento(clienteRequestDTO.getDocumento());
        nuevoCliente.setFecha_nacimiento(clienteRequestDTO.getFecha_nacimiento());
        nuevoCliente.setTelefono(clienteRequestDTO.getTelefono());
        nuevoCliente.setCorreo(clienteRequestDTO.getCorreo());
        nuevoCliente.setDireccion(clienteRequestDTO.getDireccion());

        // 3. Asignar la entidad relacionada
        nuevoCliente.setTipoDescuento(tipoDescuento);

        // 4. Guardar el nuevo cliente
        Cliente clienteGuardado = clienteRepository.save(nuevoCliente);

        // 5. Convertir a DTO de respuesta y retornar
        return ConvertirADTO(clienteGuardado);
    }

    public List<ClienteResponseDTO> ObtenerTodosLosClientes() {
        return clienteRepository.findAll().stream()
            .map(this::ConvertirADTO)
            .collect(Collectors.toList());
    }

    private ClienteResponseDTO ConvertirADTO(Cliente cliente){
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido(cliente.getApellido());
        dto.setDocumento(cliente.getDocumento());
        dto.setFecha_nacimiento(cliente.getFecha_nacimiento());
        dto.setTelefono(cliente.getTelefono());
        dto.setCorreo(cliente.getCorreo());
        dto.setDireccion(cliente.getDireccion());
        // Asignamos el nombre del descuento desde la entidad relacionada
        dto.setTipoDescuentoNombre(cliente.getTipoDescuento().getNombre_descuento());
        return dto;
    }
}
