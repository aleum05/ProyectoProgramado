/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class Nivel {

    //Guarda la información de cada nivel y determina su estado.
    private int numero;
    private String informacion;
    private Pregunta[] preguntas;
    private Villano villano;
    private boolean desbloqueado;
    private boolean completado;
    private int preguntaActual;

    //constructor
    public Nivel(int numero, String informacion,
            Pregunta[] preguntas, Villano villano,
            boolean desbloqueado) {

        this.numero = numero;
        this.informacion = informacion;
        this.preguntas = preguntas;
        this.villano = villano;
        this.desbloqueado = desbloqueado;
        this.completado = false;
        this.preguntaActual = 0;
    }

    //desbloquear el nivel
    public void desbloquear() {
        desbloqueado = true;
    }

    //completar el nivel
    public void completar() {
        completado = true;
    }

    //avanzar a la siguiente pregunta
    public void avanzarPregunta() {
        if (preguntas != null && preguntaActual < preguntas.length - 1) {
            preguntaActual++;
        }
    }

    //reiniciar las preguntas
    public void reiniciarPreguntas() {
        preguntaActual = 0;
    }

    //obtener la pregunta actual
    public Pregunta obtenerPreguntaActual() {

        if (preguntas != null
                && preguntaActual >= 0
                && preguntaActual < preguntas.length) {

            return preguntas[preguntaActual];
        }

        return null;
    }

    //getts
    public int getNumero() {
        return numero;
    }

    public String getInformacion() {
        return informacion;
    }

    //bbtener las preguntas mediante una copia del arreglo original.
    public Pregunta[] getPreguntas() {

        if (preguntas == null) {
            return null;
        }

        Pregunta[] copia = new Pregunta[preguntas.length];

        for (int i = 0; i < preguntas.length; i++) {
            copia[i] = preguntas[i];
        }
        return copia;
    }

    public Villano getVillano() {
        return villano;
    }

    public boolean isDesbloqueado() {
        return desbloqueado;
    }

    public boolean isCompletado() {
        return completado;
    }

    public int getPreguntaActual() {
        return preguntaActual;
    }
}//fin de la clase
