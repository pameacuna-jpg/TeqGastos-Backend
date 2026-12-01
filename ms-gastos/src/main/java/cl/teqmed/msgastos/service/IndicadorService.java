package cl.teqmed.msgastos.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Locale;

@Service
public class IndicadorService {

    private final RestTemplate restTemplate;

    public IndicadorService() {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(5000);
        factory.setReadTimeout(5000);

        this.restTemplate = new RestTemplate(factory);
    }

    public BigDecimal obtenerValor(
            String moneda, LocalDate fecha) {

        if (moneda == null || fecha == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Moneda y fecha son obligatorias");
        }

        String indicador = switch (
                moneda.trim().toUpperCase(Locale.ROOT)) {

            case "USD" -> "dolar";
            case "EUR" -> "euro";
            case "UF" -> "uf";
            case "CLP" -> "clp";

            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Moneda no soportada");
        };

        if ("clp".equals(indicador)) {
            return BigDecimal.ONE;
        }

        String fechaFormateada = fecha.format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String url = "https://findic.cl/api/"
                + indicador + "/" + fechaFormateada;

        try {

            Map<?, ?> respuesta =
                    restTemplate.getForObject(url, Map.class);

            if (respuesta != null
                    && respuesta.get("serie") instanceof List<?> serie
                    && !serie.isEmpty()
                    && serie.get(0) instanceof Map<?, ?> dato
                    && dato.get("valor") instanceof Number valor) {

                BigDecimal tasa =
                        new BigDecimal(valor.toString());

                if (tasa.signum() > 0) {
                    return tasa;
                }
            }

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No existe un indicador valido para la fecha indicada");

        } catch (RestClientException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible consultar la API de indicadores");
        }
    }
}
