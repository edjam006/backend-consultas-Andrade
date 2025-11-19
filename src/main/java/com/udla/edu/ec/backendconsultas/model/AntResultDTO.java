package com.udla.edu.ec.backendconsultas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AntResultDTO implements Serializable {
    private String cedula;
    private Double puntos; // Los puntos que tiene
    private String mensaje; // Por si queremos guardar algún error
}