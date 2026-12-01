package cl.teqmed.msgastos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GastoResponseDTO(

        Long id,
        Long rendicionId,
        LocalDate fecha,
        BigDecimal monto,
        String proveedor,
        String categoria,
        String centroCosto,
        String medioPago,
        String moneda,
        BigDecimal montoClp,
        String descripcion,
        String comprobante

) {
}