package cl.fjf.aviones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import cl.fjf.aviones.model.Avion;

// Esta interfaz se encarga de hablar directamente con la base de datos.
// No necesitamos escribir las consultas básicas (guardar, buscar, eliminar)
// porque ya vienen incluidas automáticamente.
public interface AvionRepository extends JpaRepository<Avion, Long> {

    // Consulta personalizada: cuenta cuántos aviones están disponibles (estadoAvion = true)
    @Query("SELECT COUNT(a) FROM Avion a WHERE a.estadoAvion = true")
    long countByEstadoAvionTrue();

}
