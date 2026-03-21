package Punto1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConcursoTest {

    @Test
    public void inscripcion() {

        Concurso concurso = new Concurso(LocalDate.now().minusDays(3), LocalDate.now().plusDays(3));
        Participante pepe = new Participante("Don", "Pepe");


        pepe.inscribirse(concurso);


        assertTrue(concurso.estaInscripto(pepe));
        assertEquals(0, pepe.devolverPuntos()); // no es el primer día, no suma puntos
    }

    @Test
    public void inscripcionInicio() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(3));
        Participante pepe = new Participante("Don", "Pepe");


        pepe.inscribirse(concurso);


        assertTrue(concurso.estaInscripto(pepe));
        assertEquals(10, pepe.devolverPuntos()); // es el primer día, suma puntos
    }

}
