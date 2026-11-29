/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class BancoPregunta {

    //Organiza las 15 preguntas mediante un arreglo bidimensional Pregunta[][].
    private Pregunta[][] preguntasPorNivel;

    // Constructor
    public BancoPregunta() {
        preguntasPorNivel = new Pregunta[4][5];
        cargarPreguntas();
    }

    // Cargar las preguntas de los tres niveles
    private void cargarPreguntas() {

        // NIVEL 2
        preguntasPorNivel[1][0] = new Pregunta(
                "¿Cuál es una forma de ahorrar agua?",
                new String[]{
                    "Cerrar el grifo al cepillarse",
                    "Dejar el grifo abierto",
                    "Lavar la acera con manguera"
                },
                "A"
        );

        preguntasPorNivel[1][1] = new Pregunta(
                "¿Qué debemos hacer si encontramos una fuga de agua?",
                new String[]{
                    "Ignorarla",
                    "Repararla lo antes posible",
                    "Abrir más el grifo"
                },
                "B"
        );

        preguntasPorNivel[1][2] = new Pregunta(
                "¿Cuál de estas acciones contamina el agua?",
                new String[]{
                    "Reciclar plástico",
                    "Ahorrar agua",
                    "Arrojar basura a los ríos"
                },
                "C"
        );

        preguntasPorNivel[1][3] = new Pregunta(
                "¿Para qué podemos reutilizar el agua de lluvia?",
                new String[]{
                    "Regar las plantas",
                    "Lanzarla al desagüe",
                    "Desperdiciarla"
                },
                "A"
        );

        preguntasPorNivel[1][4] = new Pregunta(
                "¿Qué debemos hacer al lavar los dientes?",
                new String[]{
                    "Mantener el grifo abierto",
                    "Cerrar el grifo mientras nos cepillamos",
                    "Dejar correr el agua"
                },
                "B"
        );

        // NIVEL 3
        preguntasPorNivel[2][0] = new Pregunta(
                "¿Qué función cumplen los árboles cerca de los ríos?",
                new String[]{
                    "Contaminan el agua",
                    "Ayudan a proteger las fuentes de agua",
                    "Impiden la lluvia"
                },
                "B"
        );

        preguntasPorNivel[2][1] = new Pregunta(
                "¿Qué puede provocar la contaminación del agua?",
                new String[]{
                    "La muerte de especies acuáticas",
                    "El aumento de agua potable",
                    "La limpieza de los ríos"
                },
                "A"
        );

        preguntasPorNivel[2][2] = new Pregunta(
                "¿Cuál es una práctica responsable al lavar un vehículo?",
                new String[]{
                    "Usar una manguera constantemente",
                    "Dejar correr el agua",
                    "Utilizar un balde con agua"
                },
                "C"
        );

        preguntasPorNivel[2][3] = new Pregunta(
                "¿Qué debemos hacer con el aceite de cocina usado?",
                new String[]{
                    "Arrojarlo al fregadero",
                    "Desecharlo de forma adecuada",
                    "Verterlo en un río"
                },
                "B"
        );

        preguntasPorNivel[2][4] = new Pregunta(
                "¿Por qué es importante proteger los humedales?",
                new String[]{
                    "Porque ayudan a conservar el agua y la biodiversidad",
                    "Porque producen basura",
                    "Porque eliminan los ecosistemas"
                },
                "A"
        );

        // NIVEL 4
        preguntasPorNivel[3][0] = new Pregunta(
                "¿Qué significa el uso sostenible del agua?",
                new String[]{
                    "Utilizarla sin límites",
                    "Evitar que otras personas la utilicen",
                    "Usarla responsablemente para protegerla"
                },
                "C"
        );

        preguntasPorNivel[3][1] = new Pregunta(
                "¿Qué puede ocurrir si se destruyen las zonas de recarga acuífera?",
                new String[]{
                    "Aumenta el agua disponible",
                    "Disminuye la disponibilidad de agua",
                    "Se limpian los ríos"
                },
                "B"
        );

        preguntasPorNivel[3][2] = new Pregunta(
                "¿Cuál es una consecuencia del desperdicio de agua?",
                new String[]{
                    "Mayor disponibilidad para todos",
                    "Menor necesidad de protegerla",
                    "Escasez de agua"
                },
                "C"
        );

        preguntasPorNivel[3][3] = new Pregunta(
                "¿Cómo podemos contribuir a proteger los ríos?",
                new String[]{
                    "Participando en jornadas de limpieza",
                    "Arrojando residuos",
                    "Destruyendo la vegetación"
                },
                "A"
        );

        preguntasPorNivel[3][4] = new Pregunta(
                "¿Por qué debemos cuidar el agua?",
                new String[]{
                    "Porque es un recurso ilimitado",
                    "Porque es esencial para la vida",
                    "Porque solamente la necesitan los animales"
                },
                "B"
        );
    }

    // Obtener una pregunta específica
    public Pregunta obtenerPregunta(int nivel, int numeroPregunta) {

        if (nivel >= 2 && nivel <= 4
                && numeroPregunta >= 0 && numeroPregunta < 5) {

            return preguntasPorNivel[nivel - 1][numeroPregunta];
        }

        return null;
    }

    //obtener todas las preguntas de un nivel mediante una copia del arreglo.
    public Pregunta[] obtenerPreguntasNivel(int nivel) {

        if (nivel >= 2 && nivel <= 4) {

            Pregunta[] copia = new Pregunta[5];

            for (int i = 0; i < copia.length; i++) {
                copia[i] = preguntasPorNivel[nivel - 1][i];
            }
            return copia;
        }
        return null;
    }
}
