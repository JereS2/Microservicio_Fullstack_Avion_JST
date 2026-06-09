package cl.fjf.aviones.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import cl.fjf.aviones.model.Avion;
import lombok.RequiredArgsConstructor;

// Esta clase se encarga de comunicarse con el microservicio externo de Aviones.
// Cuando este servicio necesita consultar aviones que viven en otro servidor, usa esta clase.
@Service
@RequiredArgsConstructor // Inyecta automáticamente las dependencias por el constructor
public class AvionMicroserviceClient {

    // Herramienta para hacer peticiones al otro microservicio de aviones
    private final WebClient.Builder webClientBuilder;

    // La dirección (URL) del microservicio externo de aviones, leída desde application.properties
    @Value("${avion.service.url}")
    private String avionServiceUrl;

    // Se conecta al microservicio externo de aviones y trae su lista de aviones.
    // Espera la respuesta antes de continuar (llamada bloqueante).
    public List<Avion> getAvionesDesdeMicroservicio() {
        return webClientBuilder.build()
                .get()
                .uri(avionServiceUrl + "/listar")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Avion>>() {})
                .block();
    }
}
