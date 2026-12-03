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
public class Partida {

    /*Es la clase que coordina el estado y las reglas de una partida completa, guarda los cuatro niveles, 
    la nutria y el historial de respuestas, procesa la respuesta y aplica el daño correspondiente, 
    comprueba si el villano fue derrotado, comprueba si la nutria perdió, habilita el siguiente nivel cuando 
    corresponde, establecen el progreso según la opción elegida y comprueba si se completaron los cuatro niveles.*/
    private Nivel[] niveles;
    private Nutria nutria;
    private BancoPregunta bancoPregunta;
    private ArrayList<Intento> historialIntentos;
    private Intento intentoActual;
    private int nivelActual;
    private boolean partidaCompletada;

    //constructor
    public Partida() {

        niveles = new Nivel[4];
        nutria = new Nutria("Nutria");
        bancoPregunta = new BancoPregunta();
        historialIntentos = new ArrayList<>();

        intentoActual = null;
        nivelActual = 0;
        partidaCompletada = false;

        crearNiveles();
    }

    //getts
    //Obtener los niveles mediante una copia del arreglo original,
    //evitando que otras clases puedan modificar directamente su estructura.
    public Nivel[] getNiveles() {

        Nivel[] copia = new Nivel[niveles.length];

        for (int i = 0; i < niveles.length; i++) {
            copia[i] = niveles[i];
        }
        return copia;
    }//fin

    public Nutria getNutria() {
        return nutria;
    }

    public BancoPregunta getBancoPregunta() {
        return bancoPregunta;
    }

    //Obtener el historial de intentos mediante una copia de la lista original.
    public ArrayList<Intento> getHistorialIntentos() {

        ArrayList<Intento> copia = new ArrayList<>();

        for (Intento intento : historialIntentos) {
            copia.add(intento);
        }
        return copia;
    }//fin

    public Intento getIntentoActual() {
        return intentoActual;
    }

    public int getNivelActualNumero() {
        return nivelActual;
    }

    public boolean isPartidaCompletada() {
        return partidaCompletada;
    }

    //crear los cuatro niveles, construye los cuatro niveles del juego y establece cuáles están desbloqueados desde el inicio.
    private void crearNiveles() {

        niveles[0] = new Nivel(
                1,
                "Información sobre la importancia y el cuidado del agua.",
                null,
                null,
                true
        );

        niveles[1] = new Nivel(
                2,
                null,
                bancoPregunta.obtenerPreguntasNivel(2),
                new Villano("Villano del nivel 2"),
                false
        );

        niveles[2] = new Nivel(
                3,
                null,
                bancoPregunta.obtenerPreguntasNivel(3),
                new Villano("Villano del nivel 3"),
                false
        );

        niveles[3] = new Nivel(
                4,
                null,
                bancoPregunta.obtenerPreguntasNivel(4),
                new Villano("Villano del nivel 4"),
                false
        );
    }//fin metodo

    //completar el nivel informativo, se encarga de marcar el nivel 1 como completado y desbloquear automáticamente el nivel 2.
    public void completarNivelInformativo() {

        if (niveles[0].isDesbloqueado()
                && !niveles[0].isCompletado()) {

            niveles[0].completar();
            niveles[1].desbloquear();
        }
    }//fin

    //seleccionar un nivel, permite seleccionar un nivel del juego, siempre que esté desbloqueado y disponible.
    public boolean seleccionarNivel(int numeroNivel) {

        if (numeroNivel < 1 || numeroNivel > 4) {
            return false;
        }
        Nivel nivel = niveles[numeroNivel - 1];

        if (!nivel.isDesbloqueado()) {
            return false;
        }
        //comprobar si existe un intento activo de otro nivel
        if (intentoActual != null
                && intentoActual.getNumeroNivel() != numeroNivel) {
            return false;
        }
        nivelActual = numeroNivel;
        //iniciar un intento si no existe uno activo
        if (numeroNivel >= 2 && intentoActual == null) {
            iniciarIntento();
        }
        return true;
    }//fin

    //obtener el nivel actual, permite obtener el objeto Nivel que corresponde al nivel que el jugador seleccionó.
    public Nivel obtenerNivelActual() {

        if (nivelActual >= 1 && nivelActual <= 4) {
            return niveles[nivelActual - 1];
        }

        return null;
    }//fin del metodo

    //iniciar un nuevo intento, prepara un intento nuevo cuando el jugador entra a uno de los niveles de combate (2, 3 o 4).
    public void iniciarIntento() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null && nivel.getNumero() >= 2 && intentoActual == null) {

            int numeroIntento = obtenerIntentosPorNivel(nivelActual) + 1;

            //restaurar las vidas de la nutria
            nutria.reiniciarVidas();

            //restaurar la resistencia del villano
            nivel.getVillano().reiniciarResistencia();

            //volver a la primera pregunta
            nivel.reiniciarPreguntas();

            //crear y guardar el nuevo intento
            intentoActual = new Intento(nivelActual, numeroIntento);
            historialIntentos.add(intentoActual);
        }
    }//fin

    //obtener la pregunta actual que el jugador debe responder en ese momento.
    public Pregunta obtenerPreguntaActual() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null && nivel.getNumero() >= 2
                && intentoActual != null) {

            return nivel.obtenerPreguntaActual();
        }
        return null;
    }//fin

    //registrar y evaluar una respuesta
    public boolean registrarRespuesta(String respuesta) {

        Nivel nivel = obtenerNivelActual();

        if (nivel == null || intentoActual == null
                || respuesta == null) {
            return false;
        }
        //validar la opción seleccionada
        if (!respuesta.equalsIgnoreCase("A")
                && !respuesta.equalsIgnoreCase("B")
                && !respuesta.equalsIgnoreCase("C")) {
            return false;
        }

        Pregunta pregunta = nivel.obtenerPreguntaActual();

        if (pregunta == null) {
            return false;
        }

        //evaluar mediante la interfaz
        Evaluable evaluacion = pregunta;
        boolean correcta = evaluacion.evaluarRespuesta(respuesta);

        //crear el registro de la respuesta
        RespuestaJugador registro = new RespuestaJugador(
                nivelActual,
                nivel.getPreguntaActual() + 1,
                respuesta.toUpperCase(),
                correcta
        );
        //guardar la respuesta en el intento
        intentoActual.registrarRespuesta(registro);

        if (correcta) {
            //reducir la resistencia del villano
            nivel.getVillano().perderResistencia();
        } else {

            //reducir una vida de la nutria
            nutria.recibirGolpe();
        }
        //comprobar si la nutria perdió
        if (nutria.estaDerrotada()) {

            finalizarIntento(false);
            return false;
        }

        //comprobar si respondió las cinco preguntas
        if (nivel.getPreguntaActual() == 4) {

            finalizarIntento(true);
        } else {
            avanzarPregunta();
        }
        return correcta;
    }//fin

    //avanzar a la siguiente pregunta, permite pasar de la pregunta actual a la siguiente dentro del nivel.
    public void avanzarPregunta() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null && nivel.getNumero() >= 2
                && intentoActual != null) {
            nivel.avanzarPregunta();
        }
    }//fin

    //finalizar el intento es uno de los más importantes porque determina qué sucede cuando el jugador 
    //termina un intento, ya sea porque ganó o porque perdió todas sus vidas.
    public void finalizarIntento(boolean ganado) {

        if (intentoActual != null) {
            intentoActual.finalizarIntento(ganado);

            if (ganado) {
                //completar el nivel actual
                obtenerNivelActual().completar();
                //desbloquear el siguiente nivel
                desbloquearSiguienteNivel();
                //comprobar si terminó el juego
                if (nivelActual == 4) {
                    completarPartida();
                }
            }
            //ya no hay un intento activo
            intentoActual = null;
        }
    }//fin metodo

    //desbloquear el siguiente nivel, se encarga de desbloquear el siguiente nivel cuando el jugador gana el nivel actual.
    public void desbloquearSiguienteNivel() {

        if (nivelActual >= 1 && nivelActual < 4) {
            niveles[nivelActual].desbloquear();
        }
    }//fin metodo

    //contar los intentos realizados en un nivel, cuenta cuántos intentos se han realizado en un nivel específico.
    public int obtenerIntentosPorNivel(int numeroNivel) {

        int cantidad = 0;

        for (Intento intento : historialIntentos) {
            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad++;
            }
        }
        return cantidad;
    }//fin del metodo

    //obtener las respuestas correctas de un nivel sumando todos sus intentos.
    public int obtenerCorrectasPorNivel(int numeroNivel) {

        int cantidad = 0;
        for (Intento intento : historialIntentos) {
            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad += intento.getPreguntasCorrectas();
            }
        }
        return cantidad;
    }//fin del metodo

    //calcula cuántas respuestas incorrectas ha acumulado el jugador en un nivel, considerando todos los intentos realizados.
    public int obtenerIncorrectasPorNivel(int numeroNivel) {

        int cantidad = 0;

        for (Intento intento : historialIntentos) {
            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad += intento.getPreguntasIncorrectas();
            }
        }
        return cantidad;
    }//fin del metodo

    //calcula el porcentaje de respuestas correctas del jugador considerando todos los intentos de todos los niveles.
    public double calcularDesempenoGlobal() {

        int correctas = 0;
        int incorrectas = 0;

        for (Intento intento : historialIntentos) {
            correctas += intento.getPreguntasCorrectas();
            incorrectas += intento.getPreguntasIncorrectas();
        }

        int totalRespuestas = correctas + incorrectas;

        if (totalRespuestas == 0) {
            return 0;
        }
        return (double) correctas / totalRespuestas * 100;
    }//fin metodo

    //comprobar si se completaron los cuatro niveles
    public void completarPartida() {

        boolean todosCompletados = true;

        for (int i = 0; i < niveles.length; i++) {
            if (!niveles[i].isCompletado()) {
                todosCompletados = false;
            }
        }
        if (todosCompletados) {
            partidaCompletada = true;
        }
    }//fin del metodo

    //reiniciar toda la partida, permite comenzar una partida completamente nueva, borrando el progreso y las estadísticas de la partida anterior.
    public void reiniciarPartida() {

        historialIntentos.clear();

        nutria.reiniciarVidas();

        intentoActual = null;
        nivelActual = 0;
        partidaCompletada = false;

        crearNiveles();
    }//fin del metodo
    
    // Devuelve un mensaje de ánimo y un consejo educativo cuando
    // el jugador pierde la partida.
    public String obtenerRetroalimentacionDerrota() {

        return "¡No te rindas, guardián! Cada intento es una "
                + "oportunidad para aprender.\n\n"
                + "Consejo: Lee con atención todas las opciones antes "
                + "de responder. Recuerda que cada respuesta correcta "
                + "reduce la resistencia del villano en 1 punto.\n\n"
                + "¡El agua todavía necesita tu ayuda!";
    }//fin

    //sirve para devolver un mensaje de ánimo y un consejo educativo cuando el jugador pierde la partida.
    public String obtenerRetroalimentacionDerrota() {
        return "¡No te rindas, guardián! Cada intento es una oportunidad "
                + "para aprender.\n\n"
                + "Consejo: Lee con atención todas las opciones antes de "
                + "responder. Recuerda que cada respuesta correcta reduce "
                + "la resistencia del villano en 1 punto.\n\n"
                + "¡El agua todavía necesita tu ayuda!";
    }//fin

}//fin de la clase
