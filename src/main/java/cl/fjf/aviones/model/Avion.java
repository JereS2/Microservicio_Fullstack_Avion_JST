package cl.fjf.aviones.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Esta clase representa un Avión en la base de datos.
// Cada vez que guardamos o leemos un avión, usamos esta estructura.
@Entity
@Table(name = "avion")
@Data               // Genera automáticamente los métodos para leer y escribir cada campo (getters y setters)
@NoArgsConstructor  // Permite crear un avión vacío sin datos
@AllArgsConstructor // Permite crear un avión con todos los datos de una vez
@Builder            // Permite construir un avión paso a paso de forma cómoda
public class Avion {

    // Número de identificación único que la base de datos genera sola
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAvion;

    // Nombre o modelo del avión (ej: "Boeing 737"). No puede estar vacío.
    @NotBlank(message = "El modelo del avión no puede estar vacío")
    private String modeloAvion;

    // Cuántas horas ha volado el avión. No puede ser un número negativo.
    @PositiveOrZero(message = "Las horas de vuelo no pueden ser negativas")
    private double horasVuelo;

    // Si el avión está disponible (true) o no disponible (false)
    private boolean estadoAvion;

    // Cuántos pasajeros puede llevar el avión. Debe ser un número mayor a cero.
    @Positive(message = "La capacidad de pasajeros no puede ser negativa")
    private int capacidadPasajeros;

    // Este campo NO se guarda en la base de datos.
    // Se usa solo para relacionar el avión con sus pasajes cuando sea necesario.
    @Transient
    private Long idPasaje;

}
