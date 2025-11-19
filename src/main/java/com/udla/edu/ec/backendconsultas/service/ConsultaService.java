package com.udla.edu.ec.backendconsultas.service;

import com.udla.edu.ec.backendconsultas.client.SRIClient;
import com.udla.edu.ec.backendconsultas.model.ContribuyenteDTO;
import com.udla.edu.ec.backendconsultas.model.RespuestaTotalDTO;
import com.udla.edu.ec.backendconsultas.model.VehiculoDTO;
import com.udla.edu.ec.backendconsultas.model.AntResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final SRIClient sriClient;
    private final AntService antService; // Usamos nuestro servicio con caché, NO el cliente directo

    public RespuestaTotalDTO realizarConsultaIntegral(String ruc, String cedula, String placa) {
        RespuestaTotalDTO respuesta = new RespuestaTotalDTO();

        // PASO 1: Validar existencia en SRI
        boolean existe = sriClient.existeContribuyente(ruc);
        if (!existe) {
            // Si no existe, retornamos null o una respuesta vacía indicando error
            return null;
        }

        // PASO 2: Obtener datos de Persona (SRI)
        ContribuyenteDTO contribuyente = sriClient.obtenerDatosPersona(ruc);
        // Marcamos manualmente que fue validado
        if (contribuyente != null) {
            contribuyente.setValidado(true);
        }
        respuesta.setDatosContribuyente(contribuyente);

        // PASO 3: Obtener datos de Vehículo (SRI)
        if (placa != null && !placa.isEmpty()) {
            VehiculoDTO vehiculo = sriClient.obtenerDatosVehiculo(placa);
            respuesta.setDatosVehiculo(vehiculo);
        }

        // PASO 4: Obtener Puntos Licencia (ANT - Con Caché Cloud)
        // Aquí llamamos al método con resiliencia que creamos antes
        AntResultDTO licencia = antService.obtenerPuntosConResiliencia(cedula);
        respuesta.setDatosLicencia(licencia);

        return respuesta;
    }
}