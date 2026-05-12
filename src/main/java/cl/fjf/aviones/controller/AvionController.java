package cl.fjf.aviones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.fjf.aviones.model.Avion;
import cl.fjf.aviones.service.AvionService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/aviones")
public class AvionController {


    @Autowired
    private AvionService avionService;

    // Listar todos los aviones
    @GetMapping("/listar")
    public ResponseEntity<List<Avion>> listarAviones() {
        return ResponseEntity.ok(avionService.listAviones());
    }

    // Obtener avión por ID
    @GetMapping("/{id}")
    public ResponseEntity<Avion> getAvionById(@NonNull@PathVariable Long id){
        Avion avion = avionService.getAvionById(id);
        return ResponseEntity.ok(avion);
    }

    // Crear nuevo avión
    @PostMapping("/crearAvion")
    public ResponseEntity<Avion> createAvion(@Valid @RequestBody @NonNull Avion avion) {
        Avion createdAvion = avionService.createAvion(avion);
        return ResponseEntity.ok(createdAvion);
    }

    // Eliminar avión
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAvion(@NonNull@PathVariable Long id) {
        boolean eliminado = avionService.deleteAvion(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(409).build(); // Conflict, no se puede eliminar un avión que está volando o que no existe
    }

    // Actualizar estado del avión
    @PostMapping("/{id}/actualizarEstado")
    public ResponseEntity<Avion> toggleEstadoAvion(@NonNull @PathVariable Long id) {
        Avion updatedAvion = avionService.toggleEstadoAvion(id);
        if (updatedAvion != null) {
            return ResponseEntity.ok(updatedAvion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Contar aviones disponibles
    @GetMapping("/contarDisponibles")
    public ResponseEntity<Long> contarAvionesDisponibles() {
        return ResponseEntity.ok(avionService.countAvionesDisponibles());
    }
    

}
