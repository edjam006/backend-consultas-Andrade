package com.udla.edu.ec.backendconsultas.service;

import com.udla.edu.ec.backendconsultas.client.ANTClient;
import com.udla.edu.ec.backendconsultas.model.AntResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AntService {

    private final ANTClient antClient;
    private final CacheManager cacheManager; // Inyectamos el gestor de caché de Spring/Redis

    // Nombre de la colección en Redis
    private final String CACHE_NAME = "puntosAnt";

    public AntResultDTO obtenerPuntosConResiliencia(String cedula) {
        // Accedemos al espacio de memoria de caché
        Cache cache = cacheManager.getCache(CACHE_NAME);

        try {
            System.out.println("Intentando conectar con ANT en tiempo real...");
            // 1. Intentamos llamar a la ANT (Web Scraper)
            AntResultDTO datosFrescos = antClient.buscarPuntos(cedula);

            if (datosFrescos != null) {
                // 2. Si responde bien, ACTUALIZAMOS la caché (put)
                if (cache != null) {
                    cache.put(cedula, datosFrescos);
                }
                return datosFrescos;
            }
        } catch (Exception e) {
            System.out.println("FALLO ANT: " + e.getMessage());
            System.out.println("Activando modo Resiliencia: Buscando en Caché...");
        }

        // 3. Si hubo error (Exception) o vino null, buscamos en CACHÉ (Fallback)
        if (cache != null) {
            Cache.ValueWrapper valorEnCache = cache.get(cedula);
            if (valorEnCache != null) {
                AntResultDTO datosCacheados = (AntResultDTO) valorEnCache.get();
                // Le agregamos una nota para saber que vino de caché
                if (datosCacheados != null) {
                    datosCacheados.setMensaje("Recuperado de Caché (Sistema ANT no disponible)");
                    return datosCacheados;
                }
            }
        }

        // 4. Si no hay nada ni en vivo ni en caché, retornamos vacío
        return new AntResultDTO(cedula, 0.0, "Sin información disponible");
    }
}