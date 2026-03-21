package Punto1;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ParticipanteTest {
    @Test
    public void inscripcionFueraDeRango() {

        Concurso concurso = new Concurso(LocalDate.now().minusDays(10), LocalDate.now().minusDays(2));
        Participante pepe = new Participante("Don", "Pepe");


        assertThrows(RuntimeException.class, () -> {
            pepe.inscribirse(concurso);
        });
    }
}
