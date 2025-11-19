package com.udla.edu.ec.backendconsultas.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
@EnableCaching // <--- ¡Importante! Esto activa la magia de la caché
public class AppConfig {

    // 1. Bean para hacer peticiones HTTP (SRI y ANT)
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // 2. Configuración de cómo se guardan los datos en Redis
    @Bean
    public RedisCacheConfiguration cacheConfiguration() {
        return RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10)) // Tiempo de vida: Los datos duran 10 min en caché
                .disableCachingNullValues() // No guardar si la ANT devuelve nulo
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));
    }
}