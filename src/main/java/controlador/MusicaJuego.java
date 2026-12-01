/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 * @author jose0
 */
public class MusicaJuego 
{
    // Almacena la canción que se está reproduciendo.
    private Clip musica;

    // Reproduce la música de fondo del juego.
    public void reproducir() 
    {
        try 
        {

            // Obtiene el archivo de música ubicado en los recursos del proyecto.
            AudioInputStream audio = AudioSystem.getAudioInputStream(
                    getClass().getResource("/audio/musica_aventura.wav"));

            // Crea el reproductor y carga el archivo de audio.
            musica = AudioSystem.getClip();
            musica.open(audio);

            // Cierra el flujo de audio después de cargarlo.
            audio.close();

            // Reproduce la canción continuamente.
            musica.loop(Clip.LOOP_CONTINUOUSLY);

        } 
        catch (Exception e) 
        {
            // Muestra un mensaje si ocurre algún problema al reproducir la música.
            System.out.println("No se pudo reproducir la música: " + e.getMessage());
        }
    }

    // Detiene la reproducción y libera el reproductor de audio.
    public void detener() 
    {
        // Comprueba que exista un reproductor antes de detenerlo.
        if (musica != null) 
        {
            musica.stop();
            musica.close();
        }
    }
}
