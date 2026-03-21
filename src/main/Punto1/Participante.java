package Punto1;

public class Participante {
    private String name;
    private String lastName;
    private int puntos;

    public Participante(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
        puntos = 0;
    }

    public void sumarPuntos(int puntos) {
        verificarPuntos(puntos);
        this.puntos += puntos;
    }
/*
    public void restarPuntos(int puntos) {
        verificarPuntos(puntos);
        this.puntos -= puntos;
    }
*/

    public int devolverPuntos() {
        return this.puntos;
    }

    public void inscribirse(Concurso c) { //deberia agregar una fecha para pasar
        if (c.estaAbiertaInscripcion())
            c.inscribirParticipante(this);
        else throw new RuntimeException("La inscripción está cerrada");
    }

    private void verificarPuntos(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("No se puede operar con puntos negativos");
        }
    }
}


