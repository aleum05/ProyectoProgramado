/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author Alejandra
 */
public class Intento {

    private ArrayList<RespuestaJugador> respuestas;
    private int numeroNivel;
    private int numeroIntento;
    private int preguntasCorrectas;
    private int preguntasIncorrectas;
    private boolean finalizado;
    private boolean ganado;

    //constructor
    public Intento(int numeroNivel, int numeroIntento) {

        this.numeroNivel = numeroNivel;
        this.numeroIntento = numeroIntento;
        this.preguntasCorrectas = 0;
        this.preguntasIncorrectas = 0;
        this.respuestas = new ArrayList<>();
        this.finalizado = false;
        this.ganado = false;
    }

    //registrar una respuesta
    public void registrarRespuesta(RespuestaJugador respuesta) {

        if (respuesta != null && !finalizado) {

            respuestas.add(respuesta);

            if (respuesta.isCorrecta()) {
                preguntasCorrectas++;
            } else {
                preguntasIncorrectas++;
            }
        }
    }

    //finalizar el intento
    public void finalizarIntento(boolean ganado) {

        if (!finalizado) {
            this.ganado = ganado;
            this.finalizado = true;
        }
    }

    //getts
    public int getNumeroNivel() {
        return numeroNivel;
    }

    public int getNumeroIntento() {
        return numeroIntento;
    }

    public int getPreguntasCorrectas() {
        return preguntasCorrectas;
    }

    public int getPreguntasIncorrectas() {
        return preguntasIncorrectas;
    }

    //Obtener las respuestas mediante una copia de la lista original.
    public ArrayList<RespuestaJugador> getRespuestas() {

        ArrayList<RespuestaJugador> copia = new ArrayList<>();

        for (RespuestaJugador respuesta : respuestas) {
            copia.add(respuesta);
        }
        return copia;
    }//fin

    public boolean isFinalizado() {
        return finalizado;
    }

    public boolean isGanado() {
        return ganado;
    }
}//fin clase
