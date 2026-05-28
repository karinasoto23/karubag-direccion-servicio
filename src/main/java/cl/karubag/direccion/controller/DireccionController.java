package cl.karubag.direccion.controller;

import cl.karubag.direccion.dto.DireccionDTO;
import cl.karubag.direccion.service.DireccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionController {

    private final DireccionService direccionService;

    public DireccionController(DireccionService direccionService) {
        this.direccionService = direccionService;
    }

    @GetMapping
    public ResponseEntity<List<DireccionDTO>> listarTodos() {
        return ResponseEntity.ok(direccionService.listarTodos());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<DireccionDTO>> listarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(direccionService.listarPorCliente(clienteId));
    }

    @GetMapping("/comuna/{comuna}")
    public ResponseEntity<List<DireccionDTO>> listarPorComuna(@PathVariable String comuna) {
        return ResponseEntity.ok(direccionService.listarPorComuna(comuna));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DireccionDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(direccionService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<DireccionDTO> crear(@Valid @RequestBody DireccionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(direccionService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DireccionDTO> actualizar(@PathVariable Long id, @Valid @RequestBody DireccionDTO dto) {
        return ResponseEntity.ok(direccionService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        direccionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
