/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.Timer;

import modelo.Intento;
import modelo.Partida;
import modelo.Pregunta;
import modelo.Nivel;

import vista.GUI_Menu;
import vista.GUI_Mapa;
import vista.GUI_Nivel1;
import vista.GUI_Batalla;
import vista.GUI_Victoria;
import vista.GUI_Derrota;
import vista.GUI_Resultados;

/**
 *
 * @author Fernis
 */
public class ControladorJuego implements ActionListener {

    private Partida partida;

    private GUI_Menu menu;
    private GUI_Mapa mapa;
    private GUI_Nivel1 nivel1;
    private GUI_Batalla batalla;
    private GUI_Victoria victoria;
    private GUI_Derrota derrota;
    private GUI_Resultados resultados;

    // Objeto encargado de reproducir y detener la música del juego.
    private MusicaJuego musicaJuego;

    // Indica si la música se encuentra encendida o apagada.
    private boolean musicaActiva;

    // Constructor que inicializa los objetos principales del juego.
    public ControladorJuego() {

        // Crea una nueva partida.
        partida = new Partida();

        // Crea el objeto encargado de controlar la música.
        musicaJuego = new MusicaJuego();

        // Establece que la música comience encendida.
        musicaActiva = true;
    }

    // Inicia la aplicación mostrando el menú principal.
    public void iniciarAplicacion() {

        // Crea la ventana del menú principal.
        menu = new GUI_Menu();

        // Inicia la reproducción de la música de fondo.
        musicaJuego.reproducir();

        // Muestra el ícono correspondiente a la música encendida.
        menu.actualizarIconoMusica(musicaActiva);

        // Registra el controlador para escuchar los eventos del menú.
        menu.addMenuListener(this);

        // Centra la ventana en la pantalla.
        menu.setLocationRelativeTo(null);

        // Hace visible el menú principal.
        menu.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        String comando = evento.getActionCommand();

        switch (comando) {

            case "JUGAR":
                mostrarMapa();
                break;

            // Cierra el juego y detiene la música antes de salir.
            case "SALIR":

                // Detiene la reproducción de la canción.
                musicaJuego.detener();

                // Finaliza la aplicación.
                System.exit(0);
                break;

            case "INSTRUCCIONES":

                JOptionPane.showMessageDialog(menu,
                        "Ayuda a Katnis a proteger el agua.\n\n"
                        + "Completa el nivel informativo y responde "
                        + "las preguntas de los combates.\n\n"
                        + "Las respuestas correctas debilitan al villano "
                        + "y las incorrectas hacen perder vidas.",
                        "Instrucciones",
                        JOptionPane.INFORMATION_MESSAGE);

                break;

            // Atiende los clics del botón que enciende o apaga la música.
            case "CAMBIAR MUSICA":

                // Ejecuta el método encargado de alternar la reproducción.
                cambiarMusica();
                break;

            case "VER RESULTADOS":
                mostrarResultados();
                break;

            case "VOLVER AL MENU":
                volverMenu();
                break;

            case "NIVEL_1":
                mostrarNivel1();
                break;

            case "NIVEL_2":
            case "NIVEL_3":
            case "NIVEL_4":

                // Selecciona el nivel de combate indicado en el mapa.
                seleccionarNivelCombate(comando);
                break;

            case "VOLVER AL MAPA":

                // Guarda el progreso del nivel actual antes de salir.
                // El intento queda registrado en el historial.
                partida.guardarYSalirDelNivelActual();

                mostrarMapa();
                break;

            case "SIGUIENTE NIVEL":

                if (partida.getNivelActualNumero() == 1) {

                    // Si estamos en el nivel informativo,
                    // iniciamos el nivel 2.
                    completarNivel1();

                } else {

                    // Si ganamos un combate, iniciamos el siguiente nivel.
                    int siguienteNivel =
                            partida.getNivelActualNumero() + 1;

                    iniciarCombate(siguienteNivel);
                }

                break;

            case "OPCION A":
                responder("A");
                break;

            case "OPCION B":
                responder("B");
                break;

            case "OPCION C":
                responder("C");
                break;

            case "REINTENTAR NIVEL":

                // Permite comenzar nuevamente el nivel después de perder.
                iniciarCombate(partida.getNivelActualNumero());
                break;
        }
    }

    // Muestra el mapa de selección de niveles.
    private void mostrarMapa() {

        ocultarVentanas();

        mapa = new GUI_Mapa();

        mapa.addMapaListener(this);

        mapa.setLocationRelativeTo(null);

        mapa.setVisible(true);
    }

    // Muestra el nivel informativo.
    private void mostrarNivel1() {

        if (!partida.seleccionarNivel(1)) {

            JOptionPane.showMessageDialog(null,
                    "No se puede acceder a este nivel.");

            return;
        }

        ocultarVentanas();

        nivel1 = new GUI_Nivel1();

        nivel1.addNivel1Listener(this);

        nivel1.setLocationRelativeTo(null);

        nivel1.setVisible(true);
    }

    // Completa el nivel informativo y permite acceder al nivel 2.
    private void completarNivel1() {

        partida.completarNivelInformativo();

        iniciarCombate(2);
    }

    // Selecciona un nivel de combate a partir del comando recibido.
    private void seleccionarNivelCombate(String comando) {

        int numeroNivel = Integer.parseInt(
                comando.substring(comando.length() - 1));

        // La selección se realiza dentro de iniciarCombate.
        // Así evitamos registrar dos intentos al entrar al mismo nivel.
        iniciarCombate(numeroNivel);
    }

    // Inicia el combate correspondiente al nivel seleccionado.
    private void iniciarCombate(int numeroNivel) {

        if (!partida.seleccionarNivel(numeroNivel)) {

            JOptionPane.showMessageDialog(null,
                    "No se puede iniciar este nivel.");

            return;
        }

        ocultarVentanas();

        batalla = new GUI_Batalla();

        batalla.configurarNivel(numeroNivel);

        batalla.prepararBatalla();

        batalla.addPreguntaListener(this);

        batalla.addVolverListener(this);

        // Muestra la pregunta correspondiente al progreso guardado.
        mostrarPreguntaActual();

        batalla.setLocationRelativeTo(null);

        batalla.setVisible(true);
    }

    // Muestra la pregunta actual que corresponde al nivel seleccionado.
    private void mostrarPreguntaActual() {

        Nivel nivel = partida.obtenerNivelActual();

        Pregunta pregunta = partida.obtenerPreguntaActual();

        if (nivel == null || pregunta == null) {
            return;
        }

        String[] opciones = pregunta.getOpciones();

        // Actualizamos el número de pregunta.
        batalla.actualizarNumeroPregunta(
                nivel.getPreguntaActual() + 1);

        // Mostramos el enunciado de la pregunta.
        batalla.mostrarPregunta(
                pregunta.getEnunciado());

        // Mostramos las tres opciones de respuesta.
        batalla.mostrarOpciones(
                opciones[0],
                opciones[1],
                opciones[2]);

        // Limpiamos la retroalimentación anterior.
        batalla.limpiarRetroalimentacion();

        // Habilitamos los botones de respuesta.
        batalla.habilitarOpciones(true);

        // Actualizamos las vidas de la nutria.
        batalla.actualizarVidas(
                partida.getNutria().getVidas());

        // Actualizamos la resistencia del villano.
        batalla.actualizarResistencia(
                nivel.getVillano().getResistencia());
    }

    // Registra y procesa la respuesta seleccionada por el jugador.
    private void responder(String respuesta) {

        Pregunta pregunta = partida.obtenerPreguntaActual();

        if (pregunta == null) {
            return;
        }

        boolean correcta = pregunta.evaluarRespuesta(respuesta);

        batalla.habilitarOpciones(false);

        partida.registrarRespuesta(respuesta);

        Nivel nivel = partida.obtenerNivelActual();

        // Actualizamos las vidas de la nutria.
        batalla.actualizarVidas(
                partida.getNutria().getVidas());

        if (nivel != null) {

            // Actualizamos la resistencia del villano.
            batalla.actualizarResistencia(
                    nivel.getVillano().getResistencia());
        }

        if (correcta) {

            batalla.mostrarRetroalimentacion(
                    "¡Correcto! ¡Muy bien! "
                    + "Has ayudado a debilitar al villano.");

        } else {

            batalla.mostrarRetroalimentacion(
                    "Respuesta incorrecta. "
                    + "Recuerda que debemos cuidar el agua, "
                    + "evitar contaminarla y no desperdiciarla.");
        }

        // Espera 1.5 segundos antes de mostrar la siguiente pregunta
        // o la ventana correspondiente al resultado del intento.
        Timer temporizador = new Timer(
                1500,
                e -> revisarResultadoRespuesta()
        );

        temporizador.setRepeats(false);

        temporizador.start();
    }

    // Comprueba si el intento terminó para mostrar la ventana
    // de victoria o derrota. Si no terminó, muestra la siguiente pregunta.
    private void revisarResultadoRespuesta() {

        if (!partida.getHistorialIntentos().isEmpty()) {

            modelo.Intento ultimo =
                    partida.getHistorialIntentos().get(
                            partida.getHistorialIntentos().size() - 1
                    );

            if (ultimo.isFinalizado()) {

                if (ultimo.isGanado()) {
                    mostrarVictoria();

                } else {
                    mostrarDerrota();
                }

                return;
            }
        }

        mostrarPreguntaActual();
    }

    // Mostrar la ventana con el mensaje de victoria.
    private void mostrarVictoria() {

        ocultarVentanas();

        victoria = new GUI_Victoria();

        // Configuramos el botón según el nivel completado.
        victoria.configurarVictoria(
                partida.getNivelActualNumero());

        victoria.addVictoriaListener(this);

        victoria.setLocationRelativeTo(null);

        victoria.setVisible(true);
    }

    // Mostrar la ventana con las estadísticas de la partida.
    private void mostrarResultados() {

        ocultarVentanas();

        resultados = new GUI_Resultados();

        int correctas = 0;
        int incorrectas = 0;

        // Obtener el historial de intentos.
        ArrayList<Intento> historial =
                partida.getHistorialIntentos();

        // Recorrer el historial utilizando un for tradicional.
        for (int i = 0; i < historial.size(); i++) {

            Intento intento = historial.get(i);

            correctas += intento.getPreguntasCorrectas();

            incorrectas += intento.getPreguntasIncorrectas();
        }

        // Calcular el total de preguntas respondidas.
        int respondidas = correctas + incorrectas;

        // Obtener el porcentaje de aciertos.
        double porcentaje =
                partida.calcularDesempenoGlobal();

        // Obtener los intentos realizados en cada nivel.
        String intentosPorNivel = "";

        for (int i = 2; i <= 4; i++) {

            intentosPorNivel += "Nivel " + i + ": "
                    + partida.obtenerIntentosPorNivel(i)
                    + " intento(s)\n";
        }

        // Mostrar las estadísticas.
        resultados.mostrarResultados(
                respondidas,
                correctas,
                incorrectas,
                porcentaje
        );

        resultados.mostrarIntentosPorNivel(
                intentosPorNivel);

        resultados.addResultadosListener(this);

        resultados.setLocationRelativeTo(null);

        resultados.setVisible(true);
    }

    // Mostrar la ventana de derrota.
    private void mostrarDerrota() {

        ocultarVentanas();

        derrota = new GUI_Derrota();

        derrota.mostrarRetroalimentacion(
                partida.obtenerRetroalimentacionDerrota());

        derrota.addDerrotaActionListener(this);

        derrota.setLocationRelativeTo(null);

        derrota.setVisible(true);
    }

    // Volver al menú principal.
    private void volverMenu() {

        ocultarVentanas();

        if (menu == null) {

            menu = new GUI_Menu();

            menu.addMenuListener(this);
        }

        menu.setLocationRelativeTo(null);

        menu.setVisible(true);
    }

    // Ocultar todas las ventanas que se encuentren abiertas.
    private void ocultarVentanas() {

        if (menu != null) {
            menu.setVisible(false);
        }

        if (mapa != null) {
            mapa.setVisible(false);
        }

        if (nivel1 != null) {
            nivel1.setVisible(false);
        }

        if (batalla != null) {
            batalla.setVisible(false);
        }

        if (victoria != null) {
            victoria.setVisible(false);
        }

        if (derrota != null) {
            derrota.setVisible(false);
        }

        if (resultados != null) {
            resultados.setVisible(false);
        }
    }

    // Cambia el estado de la música cuando el usuario presiona el botón.
    private void cambiarMusica() {

        // Comprueba si la música se encuentra encendida.
        if (musicaActiva) {

            // Detiene la música y actualiza su estado.
            musicaJuego.detener();

            musicaActiva = false;

        } else {

            // Vuelve a reproducir la música y actualiza su estado.
            musicaJuego.reproducir();

            musicaActiva = true;
        }

        // Actualiza el ícono del botón según el nuevo estado de la música.
        menu.actualizarIconoMusica(musicaActiva);
    }

}//Fin de ControladorJuego