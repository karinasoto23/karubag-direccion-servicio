package cl.karubag.direccion.service;

import cl.karubag.direccion.dto.DireccionDTO;
import cl.karubag.direccion.model.Direccion;
import cl.karubag.direccion.repository.DireccionRepository;
import cl.karubag.direccion.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DireccionService {

    private final DireccionRepository direccionRepository;

    public DireccionService(DireccionRepository direccionRepository) {
        this.direccionRepository = direccionRepository;
    }

    public List<DireccionDTO> listarTodos() {
        return direccionRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<DireccionDTO> listarPorCliente(Long clienteId) {
        return direccionRepository.findByClienteId(clienteId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<DireccionDTO> listarPorComuna(String comuna) {
        return direccionRepository.findByComuna(comuna)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public DireccionDTO obtenerPorId(Long id) {
        Direccion direccion = direccionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dirección no encontrada con id: " + id));
        return toDTO(direccion);
    }

    public DireccionDTO crear(DireccionDTO dto) {
        return toDTO(direccionRepository.save(toEntity(dto)));
    }

    public DireccionDTO actualizar(Long id, DireccionDTO dto) {
        Direccion direccion = direccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dirección no encontrada con id: " + id));
        direccion.setClienteId(dto.getClienteId());
        direccion.setCalle(dto.getCalle());
        direccion.setNumero(dto.getNumero());
        direccion.setComuna(dto.getComuna());
        direccion.setRegion(dto.getRegion());
        direccion.setReferencia(dto.getReferencia());
        direccion.setActivo(dto.getActivo());
        return toDTO(direccionRepository.save(direccion));
    }

    public void eliminar(Long id) {
        direccionRepository.deleteById(id);
    }

    private DireccionDTO toDTO(Direccion d) {
        DireccionDTO dto = new DireccionDTO();
        dto.setId(d.getId());
        dto.setClienteId(d.getClienteId());
        dto.setCalle(d.getCalle());
        dto.setNumero(d.getNumero());
        dto.setComuna(d.getComuna());
        dto.setRegion(d.getRegion());
        dto.setReferencia(d.getReferencia());
        dto.setActivo(d.getActivo());
        return dto;
    }

    private Direccion toEntity(DireccionDTO dto) {
        Direccion d = new Direccion();
        d.setClienteId(dto.getClienteId());
        d.setCalle(dto.getCalle());
        d.setNumero(dto.getNumero());
        d.setComuna(dto.getComuna());
        d.setRegion(dto.getRegion());
        d.setReferencia(dto.getReferencia());
        d.setActivo(dto.getActivo() != null ? dto.getActivo() : true);
        return d;
    }
}