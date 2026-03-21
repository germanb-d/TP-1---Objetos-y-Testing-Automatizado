package Punto1;

import java.time.LocalDate;
import java.util.ArrayList;

public class Concurso {
    private ArrayList<Participante> inscriptos;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Concurso(LocalDate fechaInicio, LocalDate fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.inscriptos = new ArrayList<>();
    }

    public void inscribirParticipante(Participante p) {
        //validarParticipante(p); seria mejor esto en participante porque es quien se conoce a si mismo? si solo valido null
        if (LocalDate.now().isEqual(fechaInicio)) p.sumarPuntos(10);
        inscriptos.add(p);
    }

    public boolean estaAbiertaInscripcion() {
        return !LocalDate.now().isBefore(fechaInicio) && !LocalDate.now().isAfter(fechaFin);
    }

    public boolean estaInscripto(Participante p) { // para al hacer el test validar que este el participante
        return inscriptos.contains(p);
    }

    private void validarParticipante(Participante p) {
        // Completar
    }
}
