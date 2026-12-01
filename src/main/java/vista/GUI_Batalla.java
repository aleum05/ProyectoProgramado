/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;
import java.awt.Image;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
/**
 *
 * @author Alejandra
 */
public class GUI_Batalla extends javax.swing.JFrame 
{    
    /**
     * Creates new form GUI_Batalla
     */
    
    public GUI_Batalla()
    {
        initComponents();
        
        // Configuramos el área de la pregunta.
        txtPregunta.setEditable(false);
        txtPregunta.setLineWrap(true);
        txtPregunta.setWrapStyleWord(true);

        // Configuramos las opciones.
        txtOpcionA.setEditable(false);
        txtOpcionA.setLineWrap(true);
        txtOpcionA.setWrapStyleWord(true);

        txtOpcionB.setEditable(false);
        txtOpcionB.setLineWrap(true);
        txtOpcionB.setWrapStyleWord(true);

        txtOpcionC.setEditable(false);
        txtOpcionC.setLineWrap(true);
        txtOpcionC.setWrapStyleWord(true);

        // Configuramos la retroalimentación.
        txtRetroAlimentacion.setEditable(false);
        txtRetroAlimentacion.setLineWrap(true);
        txtRetroAlimentacion.setWrapStyleWord(true);
    }
    
    
    // Actualiza el número de pregunta.
    public void actualizarNumeroPregunta(int numero) {

        lblNumeroPregunta.setText("Pregunta " + numero + " de 5");

    }//Fin de actualizarNumeroPregunta


    // Muestra el enunciado de la pregunta.
    public void mostrarPregunta(String pregunta) {

        txtPregunta.setText(pregunta);

    }//Fin de mostrarPregunta


    // Muestra las tres opciones de respuesta.
    public void mostrarOpciones(String a, String b, String c) {

        txtOpcionA.setText(a);
        txtOpcionB.setText(b);
        txtOpcionC.setText(c);

    }//Fin de mostrarOpciones


    // Muestra la retroalimentación de la respuesta.
    public void mostrarRetroalimentacion(String texto) {

        txtRetroAlimentacion.setText(texto);

    }//Fin de mostrarRetroalimentacion


    // Limpia el área de retroalimentación.
    public void limpiarRetroalimentacion() {

        txtRetroAlimentacion.setText("");

    }//Fin de limpiarRetroalimentacion


    // Habilita o deshabilita los botones de respuesta.
    public void habilitarOpciones(boolean habilitar) {

        btnOpcionA.setEnabled(habilitar);
        btnOpcionB.setEnabled(habilitar);
        btnOpcionC.setEnabled(habilitar);

    }//Fin de habilitarOpciones


    // Conecta los botones de respuesta con el controlador.
    public void addPreguntaListener(ActionListener listener) {

        btnOpcionA.setActionCommand("OPCION A");
        btnOpcionB.setActionCommand("OPCION B");
        btnOpcionC.setActionCommand("OPCION C");

        btnOpcionA.addActionListener(listener);
        btnOpcionB.addActionListener(listener);
        btnOpcionC.addActionListener(listener);

    }//Fin de addPreguntaListener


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
                getClass().getResource("/images/fondo_nivel3.png")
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
                getClass().getResource("/images/fondo_nivel4.png")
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
    
        // Ajustar el tamaño de la imagen de fondo.
    private void ajustarFondo(String ruta) {

        ImageIcon imagen = new ImageIcon(
                getClass().getResource(ruta));

        Image imagenAjustada = imagen.getImage().getScaledInstance(
                lblFondoBatalla.getWidth(),
                lblFondoBatalla.getHeight(),
                Image.SCALE_SMOOTH);

        lblFondoBatalla.setIcon(new ImageIcon(imagenAjustada));
    }//

    // Prepara los indicadores y las preguntas al comenzar una batalla.
    public void prepararBatalla()
    {
        // Restablecemos las tres vidas de Katnis.
        actualizarVidas(3);

        // Restablecemos los cinco puntos de resistencia del villano.
        actualizarResistencia(5);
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
        lblNumeroPregunta = new javax.swing.JLabel();
        spPregunta = new javax.swing.JScrollPane();
        txtPregunta = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtOpcionA = new javax.swing.JTextArea();
        btnOpcionA = new javax.swing.JButton();
        spOpcionB = new javax.swing.JScrollPane();
        txtOpcionB = new javax.swing.JTextArea();
        btnOpcionB = new javax.swing.JButton();
        spOpcionC = new javax.swing.JScrollPane();
        txtOpcionC = new javax.swing.JTextArea();
        btnOpcionC = new javax.swing.JButton();
        spRetroAlimentacion = new javax.swing.JScrollPane();
        txtRetroAlimentacion = new javax.swing.JTextArea();
        lblRetroAlimentacion = new javax.swing.JLabel();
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

        pnlPreguntas.setBackground(new java.awt.Color(0, 153, 102));
        pnlPreguntas.setPreferredSize(new java.awt.Dimension(760, 440));

        lblNumeroPregunta.setBackground(new java.awt.Color(255, 255, 255));
        lblNumeroPregunta.setFont(new java.awt.Font("Viner Hand ITC", 1, 14)); // NOI18N
        lblNumeroPregunta.setText("Pregunta 1 de 5");

        txtPregunta.setEditable(false);
        txtPregunta.setColumns(20);
        txtPregunta.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtPregunta.setRows(5);
        spPregunta.setViewportView(txtPregunta);

        txtOpcionA.setEditable(false);
        txtOpcionA.setColumns(20);
        txtOpcionA.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtOpcionA.setRows(5);
        jScrollPane4.setViewportView(txtOpcionA);

        btnOpcionA.setFont(new java.awt.Font("Viner Hand ITC", 1, 14)); // NOI18N
        btnOpcionA.setText("OPCION A");

        txtOpcionB.setEditable(false);
        txtOpcionB.setColumns(20);
        txtOpcionB.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtOpcionB.setRows(5);
        spOpcionB.setViewportView(txtOpcionB);

        btnOpcionB.setFont(new java.awt.Font("Viner Hand ITC", 1, 14)); // NOI18N
        btnOpcionB.setText("OPCION B");

        txtOpcionC.setEditable(false);
        txtOpcionC.setColumns(20);
        txtOpcionC.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtOpcionC.setRows(5);
        spOpcionC.setViewportView(txtOpcionC);

        btnOpcionC.setFont(new java.awt.Font("Viner Hand ITC", 1, 14)); // NOI18N
        btnOpcionC.setText("OPCION C");

        txtRetroAlimentacion.setEditable(false);
        txtRetroAlimentacion.setColumns(20);
        txtRetroAlimentacion.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        txtRetroAlimentacion.setRows(5);
        spRetroAlimentacion.setViewportView(txtRetroAlimentacion);

        lblRetroAlimentacion.setFont(new java.awt.Font("Viner Hand ITC", 1, 14)); // NOI18N
        lblRetroAlimentacion.setText("RETROALIMENTACIÓN:");

        javax.swing.GroupLayout pnlPreguntasLayout = new javax.swing.GroupLayout(pnlPreguntas);
        pnlPreguntas.setLayout(pnlPreguntasLayout);
        pnlPreguntasLayout.setHorizontalGroup(
            pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlPreguntasLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addGap(260, 260, 260)
                            .addComponent(lblNumeroPregunta))
                        .addComponent(spPregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addComponent(btnOpcionA)
                            .addGap(70, 70, 70)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addComponent(btnOpcionB)
                            .addGap(70, 70, 70)
                            .addComponent(spOpcionB, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addComponent(btnOpcionC)
                            .addGap(71, 71, 71)
                            .addComponent(spOpcionC, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addComponent(lblRetroAlimentacion)
                            .addGap(57, 57, 57)
                            .addComponent(spRetroAlimentacion, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        pnlPreguntasLayout.setVerticalGroup(
            pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlPreguntasLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblNumeroPregunta)
                    .addGap(17, 17, 17)
                    .addComponent(spPregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(30, 30, 30)
                    .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnOpcionA, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnOpcionB, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(spOpcionB, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnOpcionC, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(spOpcionC, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(pnlPreguntasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnlPreguntasLayout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(lblRetroAlimentacion, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(spRetroAlimentacion, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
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

        lblNombreNivel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/titulo_nivel_2_900x300.png"))); // NOI18N
        pnlFondoBatalla.add(lblNombreNivel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, -1, -1));

        btnVolverMapa.setBackground(new java.awt.Color(0, 204, 153));
        btnVolverMapa.setFont(new java.awt.Font("Viner Hand ITC", 1, 18)); // NOI18N
        btnVolverMapa.setText("VOLVER AL MAPA");
        btnVolverMapa.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        pnlFondoBatalla.add(btnVolverMapa, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 730, -1, -1));

        lblFondoBatalla.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo_nivel2.png"))); // NOI18N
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
    private javax.swing.JButton btnOpcionA;
    private javax.swing.JButton btnOpcionB;
    private javax.swing.JButton btnOpcionC;
    private javax.swing.JButton btnVolverMapa;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblFondoBatalla;
    private javax.swing.JLabel lblNombreNivel;
    private javax.swing.JLabel lblNumeroPregunta;
    private javax.swing.JLabel lblNutria;
    private javax.swing.JLabel lblNutriaIcono;
    private javax.swing.JLabel lblRetroAlimentacion;
    private javax.swing.JLabel lblVida1;
    private javax.swing.JLabel lblVida2;
    private javax.swing.JLabel lblVida3;
    private javax.swing.JLabel lblVillana;
    private javax.swing.JLabel lblVillanaIcono;
    private javax.swing.JPanel pnlFondoBatalla;
    private javax.swing.JPanel pnlPreguntas;
    private javax.swing.JScrollPane spOpcionB;
    private javax.swing.JScrollPane spOpcionC;
    private javax.swing.JScrollPane spPregunta;
    private javax.swing.JScrollPane spRetroAlimentacion;
    private javax.swing.JTextArea txtOpcionA;
    private javax.swing.JTextArea txtOpcionB;
    private javax.swing.JTextArea txtOpcionC;
    private javax.swing.JTextArea txtPregunta;
    private javax.swing.JTextArea txtRetroAlimentacion;
    // End of variables declaration//GEN-END:variables
}
