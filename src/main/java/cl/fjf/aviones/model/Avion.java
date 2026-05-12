package cl.fjf.aviones.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "avion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Avion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAvion;
    
    @NotBlank(message = "El modelo del avión no puede estar vacío")
    private String modeloAvion;

    @PositiveOrZero(message = "Las horas de vuelo no pueden ser negativas")
    private double horasVuelo;

    private boolean estadoAvion;

    @Positive(message = "La capacidad de pasajeros no puede ser negativa")
    private int capacidadPasajeros;


}
