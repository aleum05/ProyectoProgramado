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

    /*Es la clase que coordina el estado y las reglas de una partida completa,
    guarda los cuatro niveles, la nutria y el historial de respuestas,
    procesa la respuesta y aplica el daño correspondiente, comprueba si el
    villano fue derrotado, comprueba si la nutria perdió, habilita el siguiente
    nivel cuando corresponde, establece el progreso según la opción elegida
    y comprueba si se completaron los cuatro niveles.*/

    private Nivel[] niveles;
    private Nutria nutria;
    private BancoPregunta bancoPregunta;
    private ArrayList<Intento> historialIntentos;
    private Intento intentoActual;
    private int nivelActual;
    private boolean partidaCompletada;

    // Arreglo que guarda las vidas de la nutria de cada nivel.
    private int[] vidasGuardadasPorNivel;

    // Arreglo que indica si un nivel ya tiene progreso guardado.
    private boolean[] progresoIniciadoPorNivel;

    // Constructor
    public Partida() {

        niveles = new Nivel[4];
        nutria = new Nutria("Nutria");
        bancoPregunta = new BancoPregunta();
        historialIntentos = new ArrayList<>();

        intentoActual = null;
        nivelActual = 0;
        partidaCompletada = false;

        // Inicializar los arreglos que guardan el progreso de cada nivel.
        vidasGuardadasPorNivel = new int[4];
        progresoIniciadoPorNivel = new boolean[4];

        crearNiveles();
    }

    // Getters

    // Obtener los niveles mediante una copia del arreglo original,
    // evitando que otras clases puedan modificar directamente su estructura.
    public Nivel[] getNiveles() {

        Nivel[] copia = new Nivel[niveles.length];

        for (int i = 0; i < niveles.length; i++) {
            copia[i] = niveles[i];
        }

        return copia;
    }

    public Nutria getNutria() {
        return nutria;
    }

    public BancoPregunta getBancoPregunta() {
        return bancoPregunta;
    }

    // Obtener el historial de intentos mediante una copia de la lista original.
    public ArrayList<Intento> getHistorialIntentos() {

        ArrayList<Intento> copia = new ArrayList<>();

        for (Intento intento : historialIntentos) {
            copia.add(intento);
        }

        return copia;
    }

    public Intento getIntentoActual() {
        return intentoActual;
    }

    public int getNivelActualNumero() {
        return nivelActual;
    }

    public boolean isPartidaCompletada() {
        return partidaCompletada;
    }

    // Crear los cuatro niveles, construye los cuatro niveles del juego
    // y establece cuáles están desbloqueados desde el inicio.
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
    }

    // Completar el nivel informativo, se encarga de marcar el nivel 1
    // como completado y desbloquear automáticamente el nivel 2.
    public void completarNivelInformativo() {

        if (niveles[0].isDesbloqueado()
                && !niveles[0].isCompletado()) {

            niveles[0].completar();
            niveles[1].desbloquear();
        }
    }

    // Seleccionar un nivel, permite seleccionar un nivel del juego,
    // siempre que esté desbloqueado y disponible.
    public boolean seleccionarNivel(int numeroNivel) {

        if (numeroNivel < 1 || numeroNivel > 4) {
            return false;
        }

        Nivel nivel = niveles[numeroNivel - 1];

        if (!nivel.isDesbloqueado()) {
            return false;
        }

        // Comprobar si existe un intento activo de otro nivel.
        // Si se cambia de nivel, se guarda el progreso anterior.
        if (intentoActual != null
                && intentoActual.getNumeroNivel() != numeroNivel) {

            guardarYSalirDelNivelActual();
        }

        nivelActual = numeroNivel;

        // Iniciar un nuevo intento si se selecciona un nivel de combate
        // y actualmente no existe un intento activo.
        if (numeroNivel >= 2 && intentoActual == null) {
            prepararEntradaAlNivel(numeroNivel);
        }

        return true;
    }

    // Guardar el progreso del nivel actual.
    // Se conserva la cantidad de vidas y el avance de las preguntas.
    // El intento anterior permanece en el historial.
    public void guardarYSalirDelNivelActual() {

        if (intentoActual != null) {

            int indice = nivelActual - 1;

            if (indice >= 1 && indice < 4) {

                vidasGuardadasPorNivel[indice] =
                        nutria.getVidas();
            }

            // Se libera el intento actual para poder entrar a otro nivel.
            intentoActual = null;
        }
    }

    // Preparar la entrada a un nivel de combate.
    // Cada entrada crea un nuevo intento, pero conserva el progreso
    // cuando el jugador solamente había salido del nivel.
    private void prepararEntradaAlNivel(int numeroNivel) {

        int indice = numeroNivel - 1;
        Nivel nivel = niveles[indice];

        // Comprobar si el nivel no tiene progreso anterior.
        if (!progresoIniciadoPorNivel[indice]) {

            // Si es la primera entrada o el intento anterior terminó,
            // se comienza nuevamente desde la primera pregunta.
            nivel.reiniciarPreguntas();

            // Recuperar la resistencia inicial del villano.
            nivel.getVillano().reiniciarResistencia();

            // Inicializar las vidas guardadas.
            vidasGuardadasPorNivel[indice] =
                    nutria.getVidasMaximas();

            progresoIniciadoPorNivel[indice] = true;
        }

        // Recuperar las vidas correspondientes al nivel seleccionado.
        nutria.restaurarVidas(
                vidasGuardadasPorNivel[indice]);

        // Calcular el número del nuevo intento.
        int numeroIntento =
                obtenerIntentosPorNivel(numeroNivel) + 1;

        // Crear y guardar el nuevo intento.
        intentoActual = new Intento(
                numeroNivel,
                numeroIntento
        );

        historialIntentos.add(intentoActual);
    }

    // Obtener el nivel actual, permite obtener el objeto Nivel
    // que corresponde al nivel que el jugador seleccionó.
    public Nivel obtenerNivelActual() {

        if (nivelActual >= 1 && nivelActual <= 4) {
            return niveles[nivelActual - 1];
        }

        return null;
    }

    // Iniciar un nuevo intento, prepara un intento cuando el jugador
    // entra a uno de los niveles de combate (2, 3 o 4).
    public void iniciarIntento() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null
                && nivel.getNumero() >= 2
                && intentoActual == null) {

            prepararEntradaAlNivel(nivelActual);
        }
    }

    // Obtener la pregunta actual que el jugador debe responder.
    public Pregunta obtenerPreguntaActual() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null
                && nivel.getNumero() >= 2
                && intentoActual != null) {

            return nivel.obtenerPreguntaActual();
        }

        return null;
    }

    // Registrar y evaluar una respuesta.
    public boolean registrarRespuesta(String respuesta) {

        Nivel nivel = obtenerNivelActual();

        if (nivel == null
                || intentoActual == null
                || respuesta == null) {

            return false;
        }

        // Validar la opción seleccionada.
        if (!respuesta.equalsIgnoreCase("A")
                && !respuesta.equalsIgnoreCase("B")
                && !respuesta.equalsIgnoreCase("C")) {

            return false;
        }

        Pregunta pregunta = nivel.obtenerPreguntaActual();

        if (pregunta == null) {
            return false;
        }

        // Evaluar mediante la interfaz.
        Evaluable evaluacion = pregunta;

        boolean correcta = evaluacion.evaluarRespuesta(respuesta);

        // Crear el registro de la respuesta.
        RespuestaJugador registro = new RespuestaJugador(
                nivelActual,
                nivel.getPreguntaActual() + 1,
                respuesta.toUpperCase(),
                correcta
        );

        // Guardar la respuesta en el intento.
        intentoActual.registrarRespuesta(registro);

        if (correcta) {

            // Reducir la resistencia del villano.
            nivel.getVillano().perderResistencia();

        } else {

            // Reducir una vida de la nutria.
            nutria.recibirGolpe();
        }

        // Comprobar si la nutria perdió.
        if (nutria.estaDerrotada()) {

            finalizarIntento(false);
            return false;
        }

        // Comprobar si respondió las cinco preguntas.
        if (nivel.getPreguntaActual() == 4) {

            finalizarIntento(true);

        } else {

            avanzarPregunta();
        }

        return correcta;
    }

    // Avanzar a la siguiente pregunta, permite pasar de la pregunta
    // actual a la siguiente dentro del nivel.
    public void avanzarPregunta() {

        Nivel nivel = obtenerNivelActual();

        if (nivel != null
                && nivel.getNumero() >= 2
                && intentoActual != null) {

            nivel.avanzarPregunta();
        }
    }

    // Finalizar el intento. Este método determina qué sucede cuando
    // el jugador termina un intento, ya sea porque ganó o perdió.
    public void finalizarIntento(boolean ganado) {

        if (intentoActual != null) {

            intentoActual.finalizarIntento(ganado);

            if (ganado) {

                // Completar el nivel actual.
                obtenerNivelActual().completar();

                // Desbloquear el siguiente nivel.
                desbloquearSiguienteNivel();

                // Comprobar si terminó el juego.
                if (nivelActual == 4) {
                    completarPartida();
                }
            }

            // El intento terminó. Si vuelve a entrar al nivel,
            // comenzará desde cero porque ganó o perdió.
            progresoIniciadoPorNivel[nivelActual - 1] = false;

            vidasGuardadasPorNivel[nivelActual - 1] =
                    nutria.getVidasMaximas();

            // Ya no existe un intento activo.
            intentoActual = null;
        }
    }

    // Desbloquear el siguiente nivel, se encarga de desbloquear
    // el siguiente nivel cuando el jugador gana el nivel actual.
    public void desbloquearSiguienteNivel() {

        if (nivelActual >= 1 && nivelActual < 4) {
            niveles[nivelActual].desbloquear();
        }
    }

    // Contar los intentos realizados en un nivel,
    // cuenta cuántos intentos se han realizado en un nivel específico.
    public int obtenerIntentosPorNivel(int numeroNivel) {

        int cantidad = 0;

        for (Intento intento : historialIntentos) {

            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad++;
            }
        }

        return cantidad;
    }

    // Obtener las respuestas correctas de un nivel,
    // sumando todos sus intentos.
    public int obtenerCorrectasPorNivel(int numeroNivel) {

        int cantidad = 0;

        for (Intento intento : historialIntentos) {

            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad += intento.getPreguntasCorrectas();
            }
        }

        return cantidad;
    }

    // Calcular cuántas respuestas incorrectas ha acumulado el jugador
    // en un nivel, considerando todos los intentos realizados.
    public int obtenerIncorrectasPorNivel(int numeroNivel) {

        int cantidad = 0;

        for (Intento intento : historialIntentos) {

            if (intento.getNumeroNivel() == numeroNivel) {
                cantidad += intento.getPreguntasIncorrectas();
            }
        }

        return cantidad;
    }

    // Calcular el porcentaje de respuestas correctas considerando
    // todos los intentos de todos los niveles.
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
    }

    // Comprobar si se completaron los cuatro niveles.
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
    }

    // Reiniciar toda la partida, permite comenzar una partida
    // completamente nueva, borrando el progreso y las estadísticas.
    public void reiniciarPartida() {

        historialIntentos.clear();

        nutria.reiniciarVidas();

        intentoActual = null;
        nivelActual = 0;
        partidaCompletada = false;

        // Reiniciar también los datos de progreso de cada nivel.
        vidasGuardadasPorNivel = new int[4];
        progresoIniciadoPorNivel = new boolean[4];

        crearNiveles();
    }

    // Devuelve un mensaje de ánimo y un consejo educativo
    // cuando el jugador pierde la partida.
    public String obtenerRetroalimentacionDerrota() {

        return "¡No te rindas, guardián! Cada intento es una "
                + "oportunidad para aprender.\n\n"
                + "Consejo: Lee con atención todas las opciones antes "
                + "de responder. Recuerda que cada respuesta correcta "
                + "reduce la resistencia del villano en 1 punto.\n\n"
                + "¡El agua todavía necesita tu ayuda!";
    }

}