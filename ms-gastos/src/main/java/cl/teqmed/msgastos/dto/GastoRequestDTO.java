package cl.teqmed.msgastos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GastoRequestDTO(

        Long rendicionId,
        LocalDate fecha,
        BigDecimal monto,
        String proveedor,
        String categoria,
        String centroCosto,
        String medioPago,
        String moneda,
        String descripcion,
        String comprobante

) {
}