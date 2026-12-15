package cesur.dam.huellas.models;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Mascota {

    public static final List<String> ESPECIES = List.of("Perro", "Gato", "Conejo", "Ave", "Otro");

    private Integer id;

    private String nombre;

    private String especie;

    private LocalDate fechaNacimiento;

    private String nombreDueno;

    private String telefonoDueno;

    private LocalDate ultimaVisita;

    private List<Visita> visitas = new ArrayList<>();

    public Mascota(Integer id, String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public void addVisita(Visita visita) {
        visitas.add(visita);
        if (ultimaVisita == null || visita.getFecha().isAfter(ultimaVisita)) {
            ultimaVisita = visita.getFecha();
        }
    }

    public double getTotalFacturado() {
        double total = 0;
        for (Visita visita : visitas) {
            total += visita.getImporte();
        }
        return total;
    }
}
