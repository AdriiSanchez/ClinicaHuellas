package cesur.dam.huellas.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visita {

    private Integer id;

    private LocalDate fecha;

    private String motivo;

    private Double importe;
}
