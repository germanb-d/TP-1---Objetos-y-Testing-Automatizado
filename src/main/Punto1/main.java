package Punto1;

import java.time.LocalDate;


public class main {
    public static void main(String[] args) {
        Concurso truco = new Concurso(LocalDate.now().minusDays(3), LocalDate.now().plusDays(1));
        Participante pepe = new Participante("Don", "Pepe");
        pepe.inscribirse(truco);

        int puntos = pepe.devolverPuntos();
        System.out.println(puntos);
    }
}