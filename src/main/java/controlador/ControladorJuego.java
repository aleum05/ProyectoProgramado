/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Partida;

/**
 *
 * @author Fernis
 */
public class ControladorJuego {
    
    private Partida partida;
    
    // Constructor del controlador
    public ControladorJuego() {
        partida = new Partida();
    }
    
    // Permite seleccionar un nivel mediante el modelo
    public boolean seleccionarNivel(int numeroNivel) {
        return partida.seleccionarNivel(numeroNivel);
    }
    
    // Permite consultar el nivel actual de la partida
    public modelo.Nivel obtenerNivelActual() {
        return partida.obtenerNivelActual();
    }
    
    // Permite consultar la pregunta actual de la partida
    public modelo.Pregunta obtenerPreguntaActual() {
        return partida.obtenerPreguntaActual();
    }
    
    // Permite registrar la respuesta del jugador
    public boolean registrarRespuesta(String respuesta) {
        return partida.registrarRespuesta(respuesta);
    }
    
    // Permite consultar las respuestas correctas de un nivel
    public int obtenerCorrectasPorNivel(int numeroNivel) {
        return partida.obtenerCorrectasPorNivel(numeroNivel);
    }
    
    // Permite consultar las respuestas incorrectas de un nivel
    public int obtenerIncorrectasPorNivel(int numeroNivel) {
        return partida.obtenerIncorrectasPorNivel(numeroNivel);
    }
    
    // Permite consultar el desempeño global de la partida
    public double calcularDesempenoGlobal() {
        return partida.calcularDesempenoGlobal();
    }
    
    // Permite avanzar a la siguiente pregunta de la partida
    public void avanzarPregunta() {
        partida.avanzarPregunta();
    }
    
    // Método encargado de iniciar el flujo del juego
    public void iniciarJuego() {
        partida.seleccionarNivel(1);
    }
    
    // Método encargado de mostrar el menú principal
    public void mostrarMenu() {
        
    }
    
    // Método encargado de gestionar el avance entre niveles
    public void avanzarNivel() {
        int siguienteNivel = partida.getNivelActualNumero() + 1;
        partida.seleccionarNivel(siguienteNivel);
    }
    
    // Permite completar el nivel informativo
    public void completarNivelInformativo() {
        partida.completarNivelInformativo();
    }
    
    // Permite consultar si la partida ya fue completada
    public boolean isPartidaCompletada() {
        return partida.isPartidaCompletada();
    }
    
    // Permite reiniciar la partida
    public void reiniciarPartida() {
        partida.reiniciarPartida();
    }
    
    // Permite consultar el número del nivel actual
    public int obtenerNivelActualNumero() {
        return partida.getNivelActualNumero();
    }
    
    // Permite consultar los intentos realizados en un nivel
    public int obtenerIntentosPorNivel(int numeroNivel) {
        return partida.obtenerIntentosPorNivel(numeroNivel);
    }
    
} //Fin clase ControladorJuego