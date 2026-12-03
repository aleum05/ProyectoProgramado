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

    // Restaura la cantidad de vidas guardadas al regresar a un nivel.
    // Esto permite que cada nivel conserve sus propias vidas.
    public void restaurarVidas(int vidasGuardadas) {

        if (vidasGuardadas < 0) {
            vidas = 0;

        } else if (vidasGuardadas > vidasMaximas) {
            vidas = vidasMaximas;

        } else {
            vidas = vidasGuardadas;
        }
    }

    // Comprueba si la nutria perdió todas sus vidas
    public boolean estaDerrotada() {
        return vidas == 0;
    }

    // Consulta la cantidad de vidas actuales
    public int getVidas() {
        return vidas;
    }

    // Consulta la cantidad máxima de vidas
    public int getVidasMaximas() {
        return vidasMaximas;
    }

    @Override
    public String obtenerDescripcion() {
        return "Soy la nutria, guardiana del agua.";
    }
}