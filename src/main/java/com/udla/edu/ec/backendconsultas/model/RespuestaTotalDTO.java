package com.udla.edu.ec.backendconsultas.model;

import lombok.Data;

@Data
public class RespuestaTotalDTO {
    private ContribuyenteDTO datosContribuyente;
    private VehiculoDTO datosVehiculo;
    private AntResultDTO datosLicencia;
}