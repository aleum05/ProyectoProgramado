/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class Pregunta implements Evaluable {

    private String enunciado;
    private String[] opciones;
    private String respuestaCorrecta;

    // Constructor
    public Pregunta(String enunciado, String[] opciones,
            String respuestaCorrecta) {

        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    // Obtener el enunciado
    public String getEnunciado() {
        return enunciado;
    }

    // Obtener las opciones
    public String[] getOpciones() {
        return opciones;
    }

    // Evaluar la respuesta seleccionada
    @Override
    public boolean evaluarRespuesta(String respuesta) {
        return respuestaCorrecta.equalsIgnoreCase(respuesta);
    }
}//fin de la clase
