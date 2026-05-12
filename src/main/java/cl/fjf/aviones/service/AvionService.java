package cl.fjf.aviones.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import cl.fjf.aviones.model.Avion;
import cl.fjf.aviones.repository.AvionRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class AvionService {

    @Autowired
    private AvionRepository avionRepository;

    //Listar todos los aviones
    public List<Avion> listAviones() {
        return avionRepository.findAll();
    }

    // Obtener avión por ID
    public Avion getAvionById(@NonNull Long id) {
        return avionRepository.findById(id).orElse(null);
    }

    // Crear nuevo avión
    public Avion createAvion(@NonNull Avion avion) {
        avion.setEstadoAvion(true);
        return avionRepository.save(avion);
    }

    // Eliminar avión por ID
    public boolean deleteAvion(@NonNull Long id) {
        Avion avion = avionRepository.findById(id).orElse(null);
        if (avion == null || !avion.isEstadoAvion()) {
            return false; // No se puede eliminar un avión que no existe o que está volando
        }
        avionRepository.deleteById(id);
        return true;
    }

    // Actualizar estado del avión con esto vemos si el avion esta volando o en tierra
    public Avion toggleEstadoAvion(@NonNull Long id) {
        Avion avion = avionRepository.findById(id).orElse(null);
        if (avion != null) {
            avion.setEstadoAvion(!avion.isEstadoAvion()); // Cambia el estado del avión
            return avionRepository.save(avion);
        }
        return null;
    }
    
    // Para contar los aviones disponibles (estadoAvion = true)
    public long countAvionesDisponibles() {
        return avionRepository.countByEstadoAvionTrue();
    }
}
