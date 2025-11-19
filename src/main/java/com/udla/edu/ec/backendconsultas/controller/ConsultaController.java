package com.udla.edu.ec.backendconsultas.controller;

import com.udla.edu.ec.backendconsultas.model.RespuestaTotalDTO;
import com.udla.edu.ec.backendconsultas.service.ConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/consultas") // Ruta base: http://localhost:8080/api/v1/consultas
@CrossOrigin(origins = "*") // ¡IMPORTANTE! Permite que React se conecte sin errores de bloqueo
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService consultaService;

    /**
     * Endpoint principal
     * Ejemplo de llamada:
     * GET /api/v1/consultas?ruc=1712345678001&cedula=1712345678&placa=PBA1234&correo=test@gmail.com
     */
    @GetMapping
    public ResponseEntity<RespuestaTotalDTO> consultarDatosIntegrados(
            @RequestParam String ruc,
            @RequestParam String cedula,
            @RequestParam(required = false) String placa, // La placa es opcional según el flujo
            @RequestParam String correo // El enunciado pide ingresar correo, aunque no se use en APIs, lo recibimos
    ) {

        // Aquí podrías guardar el correo en una bitácora si quisieras
        System.out.println("Consultando para usuario: " + correo);

        RespuestaTotalDTO respuesta = consultaService.realizarConsultaIntegral(ruc, cedula, placa);

        if (respuesta == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(respuesta);
    }
}