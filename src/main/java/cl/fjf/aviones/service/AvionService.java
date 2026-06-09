package cl.fjf.aviones.service;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import cl.fjf.aviones.model.Avion;
import cl.fjf.aviones.repository.AvionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

// Esta clase contiene toda la lógica del negocio relacionada con los aviones.
// Es quien decide qué se puede hacer y cómo se hace antes de tocar la base de datos.
@Service
@Transactional   // Si algo falla, los cambios en la base de datos se revierten automáticamente
@RequiredArgsConstructor // Inyecta automáticamente las dependencias por el constructor
public class AvionService {

    // Herramienta para comunicarse con la base de datos de aviones
    private final AvionRepository avionRepository;

    // Devuelve la lista completa de todos los aviones registrados
    public List<Avion> listAviones() {
        return avionRepository.findAll();
    }

    // Busca un avión por su número de ID. Si no existe, devuelve null.
    public Avion getAvionById(@NonNull Long id) {
        return avionRepository.findById(id).orElse(null);
    }

    // Registra un avión nuevo. Por defecto queda como disponible (estadoAvion = true).
    public Avion createAvion(@NonNull Avion avion) {
        avion.setEstadoAvion(true);
        return avionRepository.save(avion);
    }

    // Elimina un avión por su ID.
    // No se puede eliminar si el avión no existe o si está actualmente en uso (estadoAvion = false).
    public boolean deleteAvion(@NonNull Long id) {
        Avion avion = avionRepository.findById(id).orElse(null);
        if (avion == null || !avion.isEstadoAvion()) {
            return false;
        }
        avionRepository.deleteById(id);
        return true;
    }

    // Cambia el estado del avión: si estaba disponible lo pone como no disponible, y viceversa.
    public Avion toggleEstadoAvion(@NonNull Long id) {
        Avion avion = avionRepository.findById(id).orElse(null);
        if (avion != null) {
            avion.setEstadoAvion(!avion.isEstadoAvion());
            return avionRepository.save(avion);
        }
        return null;
    }

    // Cuenta cuántos aviones están disponibles en este momento
    public long countAvionesDisponibles() {
        return avionRepository.countByEstadoAvionTrue();
    }
}
