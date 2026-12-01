package cl.teqmed.msgastos.controller;

import cl.teqmed.msgastos.service.IndicadorService;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/indicadores")
public class IndicadorController {

    private final IndicadorService indicadorService;

    public IndicadorController(
            IndicadorService indicadorService) {

        this.indicadorService = indicadorService;
    }

    @GetMapping("/{moneda}")
    public Map<String, Object> consultarIndicador(

            @PathVariable String moneda,

            @RequestParam
            @DateTimeFormat(
                iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha) {

        BigDecimal valor =
                indicadorService.obtenerValor(
                        moneda, fecha);

        return Map.of(
                "moneda", moneda.toUpperCase(),
                "fecha", fecha.toString(),
                "valor", valor,
                "monedaDestino", "CLP"
        );
    }
}