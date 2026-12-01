/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
/**
 *
 * @author Alejandra
 */
public class GUI_Batalla extends javax.swing.JFrame 
{    
    // Objeto que contiene el panel donde se muestran las preguntas.
    private PanelPregunta panelPregunta;
    /**
     * Creates new form GUI_Batalla
     */
    public GUI_Batalla()
    {
        initComponents();
        
        // Creamos un objeto de la clase PanelPreguntas.
        panelPregunta = new PanelPregunta();

        // Establecemos las dimensiones del panel de preguntas.
        panelPregunta.setBounds(450, 250, 762, 441);

        // Agregamos el panel de preguntas al panel principal de la batalla.
        pnlFondoBatalla.add(panelPregunta);
    }
    
    // Permite que el controlador acceda al panel de preguntas.
    public PanelPregunta getPanelPregunta() 
    {
        return panelPregunta;
    }
    
    // Permite conectar los botones del panel con el controlador.
    public void addPreguntaListener(ActionListener listener) 
    {
        panelPregunta.addPreguntaListener(listener);
    }
    
    public void addVolverListener(ActionListener listener)
    {
        btnVolverMapa.setActionCommand("VOLVER AL MAPA");
        btnVolverMapa.addActionListener(listener);
    }
    
    public void actualizarResistencia(int resistencia) 
    {
        barraResistenciaVillano.setValue(resistencia);
        barraResistenciaVillano.setString(resistencia + "/5");
    }
    
        // Actualiza los corazones de Katnis según sus vidas restantes.
    public void actualizarVidas(int vidas) 
    {
        lblVida1.setVisible(vidas >= 1);
        lblVida2.setVisible(vidas >= 2);
        lblVida3.setVisible(vidas >= 3);
    }
    
    
    // Configura las imágenes y el título según el nivel seleccionado.
    public void configurarNivel(int nivel)
    {
        // Comprobamos si se seleccionó el nivel 2.
        if (nivel == 2)
        {
            // Cambiamos el fondo de batalla.
            lblFondoBatalla.setIcon(new ImageIcon(
                getClass().getResource("/images/fondo_nivel2.png")
            ));

            // Mostramos la imagen grande de la mona.
            lblVillana.setIcon(new ImageIcon(
                getClass().getResource("/images/villana_mona_400x400.png")
            ));

            // Cambiamos el retrato pequeño de la mona.
            lblVillanaIcono.setIcon(new ImageIcon(
                getClass().getResource("/images/villana_mona_retrato_160x160.png")
            ));

            // Mostramos el título del nivel 2.
            lblNombreNivel.setIcon(new ImageIcon(
                getClass().getResource("/images/titulo_nivel_2_900x300.png")
            ));
        }

        // Comprobamos si se seleccionó el nivel 3.
        else if (nivel == 3)
        {
            // Cambiamos el fondo de batalla.
            lblFondoBatalla.setIcon(new ImageIcon(
                getClass().getResource("/images/fondo_nivel3_900x550.png")
            ));

            // Mostramos la imagen grande del murciélago.
            lblVillana.setIcon(new ImageIcon(
                getClass().getResource("/images/villano_murcielago_cuerpo_completo_400x400.png")
            ));

            // Cambiamos el retrato pequeño del murciélago.
            lblVillanaIcono.setIcon(new ImageIcon(
                getClass().getResource("/images/icono_murcielago_160x160.png")
            ));

            // Mostramos el título del nivel 3.
            lblNombreNivel.setIcon(new ImageIcon(
                getClass().getResource("/images/titulo_nivel_3_900x300.png")
            ));
        }

        // Comprobamos si se seleccionó el nivel 4.
        else if (nivel == 4)
        {
            // Cambiamos el fondo de batalla.
            lblFondoBatalla.setIcon(new ImageIcon(
                getClass().getResource("/images/fondo_nivel4_900x550.png")
            ));

            // Mostramos la imagen grande del jaguar.
            lblVillana.setIcon(new ImageIcon(
                getClass().getResource("/images/villano_jaguar_cuerpo_completo_400x400.png")
            ));

            // Cambiamos el retrato pequeño del jaguar.
            lblVillanaIcono.setIcon(new ImageIcon(
                getClass().getResource("/images/icono_jaguar_160x160.png")
            ));

            // Mostramos el título del nivel 4.
            lblNombreNivel.setIcon(new ImageIcon(
                getClass().getResource("/images/titulo_nivel_4_900x300.png")
            ));
        }
    }

    // Prepara los indicadores y las preguntas al comenzar una batalla.
    public void prepararBatalla()
    {
        // Restablecemos las tres vidas de Katnis.
        actualizarVidas(3);

        // Restablecemos los cinco puntos de resistencia del villano.
        actualizarResistencia(5);

        // Limpiamos la retroalimentación de la pregunta anterior.
        panelPregunta.limpiarRetroalimentacion();

        // Habilitamos nuevamente los botones de respuesta.
        panelPregunta.habilitarOpciones(true);
    }
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondoBatalla = new javax.swing.JPanel();
        lblNutriaIcono = new javax.swing.JLabel();
        lblNutria = new javax.swing.JLabel();
        lblVillana = new javax.swing.JLabel();
        lblVillanaIcono = new javax.swing.JLabel();
        pnlPreguntas = new javax.swing.JPanel();
        lblVida1 = new javax.swing.JLabel();
        lblVida2 = new javax.swing.JLabel();
        lblVida3 = new javax.swing.JLabel();
        barraResistenciaVillano = new javax.swing.JProgressBar();
        lblNombreNivel = new javax.swing.JLabel();
        btnVolverMapa = new javax.swing.JButton();
        lblFondoBatalla = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFondoBatalla.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblNutriaIcono.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/katnis_retrato_160x160.png"))); // NOI18N
        lblNutriaIcono.setPreferredSize(new java.awt.Dimension(280, 280));
        pnlFondoBatalla.add(lblNutriaIcono, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 180, 140));

        lblNutria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/katnis_cuerpo_completo_400x400.png"))); // NOI18N
        pnlFondoBatalla.add(lblNutria, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 280, 370, -1));

        lblVillana.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/villana_mona_400x400.png"))); // NOI18N
        pnlFondoBatalla.add(lblVillana, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 290, -1, -1));

        lblVillanaIcono.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/villana_mona_retrato_160x160.png"))); // NOI18N
        pnlFondoBatalla.add(lblVillanaIcono, new org.netbeans.lib.awtextra.AbsoluteConstraints(1380, 10, -1, 120));

        javax.swing.GroupLayout pnlPreguntasLayout = new javax.swing.GroupLayout(pnlPreguntas);
        pnlPreguntas.setLayout(pnlPreguntasLayout);
        pnlPreguntasLayout.setHorizontalGroup(
            pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 762, Short.MAX_VALUE)
        );
        pnlPreguntasLayout.setVerticalGroup(
            pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 441, Short.MAX_VALUE)
        );

        pnlFondoBatalla.add(pnlPreguntas, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 320, -1, -1));

        lblVida1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/corazon_katnis_70x70.png"))); // NOI18N
        pnlFondoBatalla.add(lblVida1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 70, 80));

        lblVida2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/corazon_katnis_70x70.png"))); // NOI18N
        pnlFondoBatalla.add(lblVida2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 140, 70, 80));

        lblVida3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/corazon_katnis_70x70.png"))); // NOI18N
        pnlFondoBatalla.add(lblVida3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 140, -1, 80));

        barraResistenciaVillano.setFont(new java.awt.Font("Viner Hand ITC", 1, 18)); // NOI18N
        barraResistenciaVillano.setMaximum(5);
        barraResistenciaVillano.setToolTipText("Horizontal");
        barraResistenciaVillano.setValue(5);
        barraResistenciaVillano.setStringPainted(true);
        pnlFondoBatalla.add(barraResistenciaVillano, new org.netbeans.lib.awtextra.AbsoluteConstraints(1230, 150, 270, 30));

        lblNombreNivel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/titulo_nivel_1_900x300.png"))); // NOI18N
        pnlFondoBatalla.add(lblNombreNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, -1, -1));

        btnVolverMapa.setBackground(new java.awt.Color(0, 204, 153));
        btnVolverMapa.setFont(new java.awt.Font("Viner Hand ITC", 1, 18)); // NOI18N
        btnVolverMapa.setText("VOLVER AL MAPA");
        btnVolverMapa.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        pnlFondoBatalla.add(btnVolverMapa, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 730, -1, -1));

        lblFondoBatalla.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo_nivel2.png.png"))); // NOI18N
        pnlFondoBatalla.add(lblFondoBatalla, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondoBatalla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondoBatalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barraResistenciaVillano;
    private javax.swing.JButton btnVolverMapa;
    private javax.swing.JLabel lblFondoBatalla;
    private javax.swing.JLabel lblNombreNivel;
    private javax.swing.JLabel lblNutria;
    private javax.swing.JLabel lblNutriaIcono;
    private javax.swing.JLabel lblVida1;
    private javax.swing.JLabel lblVida2;
    private javax.swing.JLabel lblVida3;
    private javax.swing.JLabel lblVillana;
    private javax.swing.JLabel lblVillanaIcono;
    private javax.swing.JPanel pnlFondoBatalla;
    private javax.swing.JPanel pnlPreguntas;
    // End of variables declaration//GEN-END:variables
}
