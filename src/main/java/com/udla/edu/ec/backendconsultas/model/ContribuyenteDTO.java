package com.udla.edu.ec.backendconsultas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data // Lombok genera getters, setters y toString
@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos extra del SRI
public class ContribuyenteDTO {
    private String numeroRuc;
    private String razonSocial;
    private String nombreComercial;
    @JsonProperty("estadoContribuyenteRuc")
    private String estado; // Para saber si es activo
    private Boolean validado; // Campo nuestro para saber si pasó la validación
}