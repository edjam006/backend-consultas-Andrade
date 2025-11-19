package com.udla.edu.ec.backendconsultas.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VehiculoDTO {
    private String placa;
    private String marca;
    private String modelo;
    private String anio;
}