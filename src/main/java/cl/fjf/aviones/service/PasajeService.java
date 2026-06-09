package cl.fjf.aviones.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import cl.fjf.aviones.dto.PasajeDTO;
import lombok.RequiredArgsConstructor;

// Esta clase se encarga de comunicarse con el microservicio de Pasajes.
// Cuando necesitamos información de pasajes, esta clase va y la busca al otro servicio.
@Service
@RequiredArgsConstructor // Inyecta automáticamente las dependencias por el constructor
public class PasajeService {

    // Herramienta para hacer peticiones al microservicio de pasajes
    private final WebClient.Builder webClientBuilder;

    // La dirección (URL) del microservicio de pasajes, leída desde application.properties
    @Value("${pasaje.service.url}")
    private String pasajeServiceUrl;

    // Se conecta al microservicio de pasajes y trae la lista completa de todos los pasajes.
    // Espera la respuesta antes de continuar (llamada bloqueante).
    public List<PasajeDTO> listPasajes() {
        return webClientBuilder.build()
                .get()
                .uri(pasajeServiceUrl + "/allpasajes")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<PasajeDTO>>() {})
                .block();
    }
}
