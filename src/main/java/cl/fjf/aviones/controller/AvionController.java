package cl.fjf.aviones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.fjf.aviones.dto.PasajeDTO;
import cl.fjf.aviones.model.Avion;
import cl.fjf.aviones.service.AvionMicroserviceClient;
import cl.fjf.aviones.service.AvionService;
import cl.fjf.aviones.service.PasajeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


// Esta clase es la "puerta de entrada" del microservicio.
// Recibe las solicitudes que llegan desde el exterior (como desde un navegador o una app)
// y devuelve las respuestas correspondientes.
// Todas las rutas comienzan con /api/aviones
@RestController
@RequestMapping("api/aviones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permite que cualquier aplicación externa pueda consumir este servicio
public class AvionController {

    // Servicio con la lógica de aviones (operaciones sobre la base de datos propia)
    @Autowired
    private AvionService avionService;

    // Servicio que se comunica con el microservicio de Pasajes
    @Autowired
    private PasajeService pasajeService;

    // Cliente que se comunica con el microservicio externo de Aviones
    @Autowired
    private AvionMicroserviceClient avionMicroserviceClient;

    // GET /api/aviones/listar
    // Devuelve todos los aviones registrados en la base de datos
    @GetMapping("/listar")
    public ResponseEntity<List<Avion>> listarAviones() {
        return ResponseEntity.ok(avionService.listAviones());
    }

    // GET /api/aviones/{id}
    // Busca y devuelve un avión específico según su ID
    @GetMapping("/{id}")
    public ResponseEntity<String> getAvionById(@NonNull @PathVariable Long id) {
        Avion avion = avionService.getAvionById(id);
        if (avion == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontró un avión con ID " + id + ".");
        }
        return ResponseEntity.ok("Avión encontrado: " + avion.getModeloAvion() + " (ID " + avion.getIdAvion() + ")");
    }

    // POST /api/aviones/crearAvion
    // Registra un nuevo avión con los datos que llegan en el cuerpo de la solicitud
    @PostMapping("/crearAvion")
    public ResponseEntity<String> createAvion(@Valid @RequestBody @NonNull Avion avion) {
        Avion createdAvion = avionService.createAvion(avion);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Avión creado con éxito. ID: " + createdAvion.getIdAvion());
    }

    // DELETE /api/aviones/{id}
    // Elimina un avión por su ID, siempre que exista y esté disponible
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarAvion(@NonNull @PathVariable Long id) {
        boolean eliminado = avionService.deleteAvion(id);
        if (eliminado) {
            return ResponseEntity.ok("Avión con ID " + id + " eliminado correctamente.");
        }
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("No se puede eliminar el avión. O no existe o ya está volando.");
    }

    // POST /api/aviones/{id}/actualizarEstado
    // Cambia el estado del avión: si estaba disponible lo pone como no disponible, y viceversa
    @PostMapping("/{id}/actualizarEstado")
    public ResponseEntity<String> toggleEstadoAvion(@NonNull @PathVariable Long id) {
        Avion updatedAvion = avionService.toggleEstadoAvion(id);
        if (updatedAvion != null) {
            String estado = updatedAvion.isEstadoAvion() ? "disponible" : "ocupado";
            return ResponseEntity.ok("El avión con ID " + id + " ahora está " + estado + ".");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontró un avión con ID " + id + ".");
        }
    }

    // GET /api/aviones/contarDisponibles
    // Devuelve cuántos aviones están disponibles en este momento
    @GetMapping("/contarDisponibles")
    public ResponseEntity<String> contarAvionesDisponibles() {
        long disponibles = avionService.countAvionesDisponibles();
        return ResponseEntity.ok("Hay " + disponibles + " aviones disponibles.");
    }

    // GET /api/aviones/pasajes
    // Se conecta al microservicio de Pasajes y devuelve todos los pasajes disponibles
    @GetMapping("/pasajes")
    public ResponseEntity<?> listarPasajes() {
        try {
            List<PasajeDTO> pasajes = pasajeService.listPasajes();
            if (pasajes == null || pasajes.isEmpty()) {
                return ResponseEntity.ok("No hay pasajes disponibles en este momento.");
            }
            return ResponseEntity.ok(pasajes);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("Error al obtener pasajes: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error inesperado al consultar pasajes.");
        }
    }

    // GET /api/aviones/remoto/listar
    // Se conecta al microservicio externo de Aviones y devuelve su lista de aviones
    @GetMapping("/remoto/listar")
    public ResponseEntity<?> listarAvionesRemotos() {
        try {
            List<Avion> aviones = avionMicroserviceClient.getAvionesDesdeMicroservicio();
            if (aviones == null || aviones.isEmpty()) {
                return ResponseEntity.ok("No hay aviones remotos disponibles.");
            }
            return ResponseEntity.ok(aviones);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("Error al conectar con el microservicio de avión: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error inesperado al consultar el microservicio de avión.");
        }
    }
}
