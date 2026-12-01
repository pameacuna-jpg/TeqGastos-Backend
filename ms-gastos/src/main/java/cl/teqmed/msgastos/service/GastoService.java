package cl.teqmed.msgastos.service;

import cl.teqmed.msgastos.entity.Gasto;
import cl.teqmed.msgastos.repository.GastoRepository;
import cl.teqmed.msgastos.dto.GastoRequestDTO;
import cl.teqmed.msgastos.dto.GastoResponseDTO;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class GastoService {

    private final GastoRepository gastoRepository;

    public GastoService(GastoRepository gastoRepository) {
        this.gastoRepository = gastoRepository;
    }

    // Listar todos los gastos
    public List<GastoResponseDTO> listarGastos() {
        return gastoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    // Buscar entidad por ID
    private Gasto buscarEntidad(Long id) {
        return gastoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Gasto no encontrado"));
    }

    // Buscar gasto por ID
    public GastoResponseDTO buscarPorId(Long id) {
        return convertirADTO(buscarEntidad(id));
    }

    // Crear gasto
    public GastoResponseDTO crearGasto(GastoRequestDTO dto) {

        Gasto gasto = new Gasto();

        cargarDatos(gasto, dto);
        validarGasto(gasto);

        return convertirADTO(gastoRepository.save(gasto));
    }

    // Actualizar gasto
    public GastoResponseDTO actualizarGasto(
            Long id, GastoRequestDTO dto) {

        Gasto gasto = buscarEntidad(id);

        cargarDatos(gasto, dto);
        validarGasto(gasto);

        return convertirADTO(gastoRepository.save(gasto));
    }

    // Eliminar gasto
    public void eliminarGasto(Long id) {
        gastoRepository.delete(buscarEntidad(id));
    }

    // Listar por rendicion
    public List<GastoResponseDTO> listarPorRendicion(
            Long rendicionId) {

        return gastoRepository.findByRendicionId(rendicionId)
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    // Listar por categoria
    public List<GastoResponseDTO> listarPorCategoria(
            String categoria) {

        return gastoRepository.findByCategoria(categoria)
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    // Convertir RequestDTO a Entity
    private void cargarDatos(
            Gasto gasto, GastoRequestDTO dto) {

        gasto.setRendicionId(dto.rendicionId());
        gasto.setFecha(dto.fecha());
        gasto.setMonto(dto.monto());
        gasto.setProveedor(dto.proveedor());
        gasto.setCategoria(dto.categoria());
        gasto.setCentroCosto(dto.centroCosto());
        gasto.setMedioPago(dto.medioPago());
        gasto.setMoneda(dto.moneda());
        gasto.setDescripcion(dto.descripcion());
        gasto.setComprobante(dto.comprobante());
    }

    // Convertir Entity a ResponseDTO
    private GastoResponseDTO convertirADTO(Gasto gasto) {

        return new GastoResponseDTO(
                gasto.getId(),
                gasto.getRendicionId(),
                gasto.getFecha(),
                gasto.getMonto(),
                gasto.getProveedor(),
                gasto.getCategoria(),
                gasto.getCentroCosto(),
                gasto.getMedioPago(),
                gasto.getMoneda(),
                gasto.getMontoClp(),
                gasto.getDescripcion(),
                gasto.getComprobante()
        );
    }

    // Validaciones de negocio
    private void validarGasto(Gasto gasto) {

        if (gasto.getMonto() == null ||
                gasto.getMonto().compareTo(BigDecimal.ZERO) <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El monto debe ser mayor que cero");
        }

        if (gasto.getFecha() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha es obligatoria");
        }

        if (gasto.getFecha().isAfter(LocalDate.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha no puede ser futura");
        }

        if (gasto.getRendicionId() == null ||
                gasto.getRendicionId() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe indicar una rendicion valida");
        }

        validarTexto(gasto.getProveedor(), "Proveedor");
        validarTexto(gasto.getCategoria(), "Categoria");
        validarTexto(gasto.getCentroCosto(), "Centro de costo");
        validarTexto(gasto.getMedioPago(), "Medio de pago");

        if (gasto.getMoneda() == null ||
                gasto.getMoneda().isBlank()) {

            gasto.setMoneda("CLP");
        }

        if ("CLP".equalsIgnoreCase(gasto.getMoneda())) {

            gasto.setMoneda("CLP");
            gasto.setMontoClp(gasto.getMonto());

        } else {

            gasto.setMontoClp(null);
        }
    }

    private void validarTexto(String valor, String campo) {

        if (valor == null || valor.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    campo + " es obligatorio");
        }
    }
}
