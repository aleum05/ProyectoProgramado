/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class Villano extends Personaje {
//Representa al enemigo que la nutria debe derrotar en cada nivel.

    private int resistencia;
    private int resistenciaMaxima;

    //Constructor
    public Villano(String nombre) {
        super(nombre);
        this.resistencia = 5;
        this.resistenciaMaxima = 5;
    }

    //Reduce la resistencia cuando la nutria responde correctamente
    public void perderResistencia() {
        if (resistencia > 0) {
            resistencia--;
        }
    }

    //Recupera los cinco puntos de resistencia
    public void reiniciarResistencia() {
        resistencia = resistenciaMaxima;
    }

    //Consulta la resistencia actual
    public int getResistencia() {
        return resistencia;
    }

    //Consulta la resistencia máxima
    public int getResistenciaMaxima() {
        return resistenciaMaxima;
    }

    @Override
    public String obtenerDescripcion() {
        return "Acabare con toda el agua de este lugar.";
    }
}
