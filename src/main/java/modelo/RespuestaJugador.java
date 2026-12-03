/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class RespuestaJugador {
    //Guarda una pregunta educativa y comprueba si la respuesta del jugador es correcta.
    private int numeroNivel;
    private int numeroPregunta;
    private String respuestaSeleccionada;
    private boolean correcta;

    // Constructor
    public RespuestaJugador(int numeroNivel, int numeroPregunta,
            String respuestaSeleccionada, boolean correcta) {

        this.numeroNivel = numeroNivel;
        this.numeroPregunta = numeroPregunta;
        this.respuestaSeleccionada = respuestaSeleccionada;
        this.correcta = correcta;
    }

    // Getters
    public int getNumeroNivel() {
        return numeroNivel;
    }

    public int getNumeroPregunta() {
        return numeroPregunta;
    }

    public String getRespuestaSeleccionada() {
        return respuestaSeleccionada;
    }

    public boolean isCorrecta() {
        return correcta;
    }
}
