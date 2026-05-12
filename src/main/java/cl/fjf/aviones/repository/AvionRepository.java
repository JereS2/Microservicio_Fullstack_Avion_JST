package cl.fjf.aviones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import cl.fjf.aviones.model.Avion;

public interface AvionRepository extends JpaRepository<Avion, Long> {

    @Query("SELECT COUNT(a) FROM Avion a WHERE a.estadoAvion = true")
    long countByEstadoAvionTrue(); // Contar aviones disponibles (estadoAvion = true)

}
