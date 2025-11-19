package com.udla.edu.ec.backendconsultas.client;

import com.fasterxml.jackson.databind.ObjectMapper; // Necesario para convertir manual
import com.udla.edu.ec.backendconsultas.model.ContribuyenteDTO;
import com.udla.edu.ec.backendconsultas.model.VehiculoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class SRIClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper(); // Para mapear JSON manualmente

    private final String URL_EXISTENCIA = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/existePorNumeroRuc?numeroRuc=";
    private final String URL_DATOS = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/obtenerPorNumerosRuc?&ruc=";
    private final String URL_VEHICULO = "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest/BaseVehiculo/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn=";

    private HttpEntity<String> getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
        return new HttpEntity<>(headers);
    }

    public Boolean existeContribuyente(String ruc) {
        try {
            ResponseEntity<Boolean> response = restTemplate.exchange(
                    URL_EXISTENCIA + ruc,
                    HttpMethod.GET,
                    getHeaders(),
                    Boolean.class
            );
            return response.getBody();
        } catch (Exception e) {
            System.out.println("Error SRI Existencia: " + e.getMessage());
            return false;
        }
    }

    public ContribuyenteDTO obtenerDatosPersona(String ruc) {
        try {
            // 1. Pedimos la respuesta como String (JSON Crudo) para ver qué llega
            ResponseEntity<String> response = restTemplate.exchange(
                    URL_DATOS + ruc,
                    HttpMethod.GET,
                    getHeaders(),
                    String.class
            );

            String jsonResponse = response.getBody();
            System.out.println(">>> JSON RECIBIDO DEL SRI: " + jsonResponse); // ¡Aquí verás tus datos en consola!

            if (jsonResponse != null && !jsonResponse.isEmpty()) {
                // 2. El SRI devuelve una LISTA "[{...}]", así que mapeamos a un Array
                ContribuyenteDTO[] lista = objectMapper.readValue(jsonResponse, ContribuyenteDTO[].class);

                if (lista.length > 0) {
                    return lista[0]; // Devolvemos el primero
                }
            }
            return null;
        } catch (Exception e) {
            System.out.println("Error SRI Datos (Parsing): " + e.getMessage());
            return null;
        }
    }

    public VehiculoDTO obtenerDatosVehiculo(String placa) {
        try {
            ResponseEntity<VehiculoDTO> response = restTemplate.exchange(
                    URL_VEHICULO + placa,
                    HttpMethod.GET,
                    getHeaders(),
                    VehiculoDTO.class
            );
            return response.getBody();
        } catch (Exception e) {
            // El vehículo suele ser un objeto simple, pero si falla, verás el error aquí
            System.out.println("Error SRI Vehículo: " + e.getMessage());
            return null;
        }
    }
}