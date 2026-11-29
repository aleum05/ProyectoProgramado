/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Alejandra
 */
public class Nutria extends Personaje {
//Representa a la protagonista y administra su vida (corazones).

   private int vidas;
    private int vidasMaximas;

    // Constructor
    public Nutria(String nombre) {
        super(nombre);
        this.vidas = 3;
        this.vidasMaximas = 3;
    }

    // Reduce una vida cuando recibe daño
    public void recibirGolpe() {
        if (vidas > 0) {
            vidas--;
        }
    }

    // Recupera las tres vidas
    public void reiniciarVidas() {
        vidas = vidasMaximas;
    }

    // Comprueba si la nutria perdió todas sus vidas
    public boolean estaDerrotada() {
        return vidas == 0;
    }

    public int getVidas() {
        return vidas;
    }

    public int getVidasMaximas() {
        return vidasMaximas;
    }

    @Override
    public String obtenerDescripcion() {
        return "Soy la nutria, guardiana del agua.";
    }
}