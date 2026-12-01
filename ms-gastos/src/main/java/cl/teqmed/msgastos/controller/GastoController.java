package cl.teqmed.msgastos.controller;

import cl.teqmed.msgastos.dto.GastoRequestDTO;
import cl.teqmed.msgastos.dto.GastoResponseDTO;
import cl.teqmed.msgastos.service.GastoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gastos")
public class GastoController {

    private final GastoService gastoService;

    public GastoController(GastoService gastoService) {
        this.gastoService = gastoService;
    }

    // Listar todos los gastos
    @GetMapping
    public ResponseEntity<List<GastoResponseDTO>> listarGastos() {

        return ResponseEntity.ok(
                gastoService.listarGastos());
    }

    // Buscar gasto por ID
    @GetMapping("/{id}")
    public ResponseEntity<GastoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                gastoService.buscarPorId(id));
    }

    // Crear gasto
    @PostMapping
    public ResponseEntity<GastoResponseDTO> crearGasto(
            @RequestBody GastoRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(gastoService.crearGasto(dto));
    }

    // Actualizar gasto
    @PutMapping("/{id}")
    public ResponseEntity<GastoResponseDTO> actualizarGasto(
            @PathVariable Long id,
            @RequestBody GastoRequestDTO dto) {

        return ResponseEntity.ok(
                gastoService.actualizarGasto(id, dto));
    }

    // Eliminar gasto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarGasto(
            @PathVariable Long id) {

        gastoService.eliminarGasto(id);

        return ResponseEntity.noContent().build();
    }

    // Listar por rendicion
    @GetMapping("/rendicion/{rendicionId}")
    public ResponseEntity<List<GastoResponseDTO>> listarPorRendicion(
            @PathVariable Long rendicionId) {

        return ResponseEntity.ok(
                gastoService.listarPorRendicion(rendicionId));
    }

    // Listar por categoria
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<GastoResponseDTO>> listarPorCategoria(
            @PathVariable String categoria) {

        return ResponseEntity.ok(
                gastoService.listarPorCategoria(categoria));
    }
}
