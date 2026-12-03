/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import controlador.ControladorJuego;

/**
 *
 * @author Alejandra
 */
public class Principal {

    public static void main(String[] args) {

        // Inicia la aplicación en el hilo de eventos de Swing.
        javax.swing.SwingUtilities.invokeLater(() -> {

            // Crea el controlador principal del juego.
            ControladorJuego controlador = new ControladorJuego();

            // Inicia la aplicación mostrando el menú principal.
            controlador.iniciarAplicacion();

        });

    }//Fin de main
}
