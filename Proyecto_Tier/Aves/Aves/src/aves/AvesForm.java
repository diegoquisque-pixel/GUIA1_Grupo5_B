/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package aves;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 *
 * @author SAÚL -- COMPUTACIPÓN
 */
public class AvesForm extends javax.swing.JFrame {

    /**
     * Creates new form AvesForm
     */
    
public AvesForm() {
    initComponents();
    
    // ==========================================
    // 1. CONFIGURACIÓN DE TAMAÑO
    // ==========================================
    int NUEVO_ANCHO = 1200; 
    int ALTO_ACTUAL = 680;  
    
    setSize(NUEVO_ANCHO, ALTO_ACTUAL);
    setMinimumSize(new Dimension(950, 600));
    setLocationRelativeTo(null);

    // ==========================================
    // 2. FONDO CON JLayeredPane (MARGEN SUPERIOR)
    // ==========================================
    try {
        InputStream is = getClass().getResourceAsStream("/imagenes/AVESFOND.png");
        if (is == null) throw new Exception("Imagen AVESFOND.png no encontrada en /imagenes/");
        
        final BufferedImage bgImage = ImageIO.read(is);
        is.close();

        JPanel panelFondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panelFondo.setOpaque(false);

        javax.swing.JLayeredPane layeredPane = new javax.swing.JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(NUEVO_ANCHO, ALTO_ACTUAL));
        
        int margenSuperior = 180; 

        // CAPA 0: Fondo desplazado
        panelFondo.setBounds(0, margenSuperior, NUEVO_ANCHO, ALTO_ACTUAL - margenSuperior);
        layeredPane.add(panelFondo, javax.swing.JLayeredPane.DEFAULT_LAYER);

        // CAPA 1: Interfaz original (jPanel4)
        if (jPanel4 != null) {
            jPanel4.setBounds(0, 0, NUEVO_ANCHO, ALTO_ACTUAL);
            jPanel4.setOpaque(false);
            layeredPane.add(jPanel4, javax.swing.JLayeredPane.PALETTE_LAYER);
        }

        // CAPA 2: Panel contenedor del catálogo (SIN SCROLL)
        JPanel panelCatalogo = new JPanel(null); // Layout nulo para posición absoluta
        panelCatalogo.setOpaque(false);
        panelCatalogo.setBounds(0, margenSuperior, NUEVO_ANCHO, ALTO_ACTUAL - margenSuperior);
        
        // Datos de las aves con POSICIONES EXACTAS (X, Y)
        // AJUSTA ESTOS VALORES según donde estén los círculos en tu imagen AVESFOND.png
        Object[][] aves = {
            {"Amazona auropalliata", "/imagenes/Amazonaauropalliata.png", 60, 250},
            {"Ara ararauna",         "/imagenes/Araararauna.png",         230, 380},
            {"Canario silvestre",    "/imagenes/Canariosilvestre.png",    400, 450},
            {"Ara ambiguus",         "/imagenes/Araambiguus.png",         600, 380},
            {"Rhytipterna holerythra","/imagenes/Rhytipternaholerythra.png", 770, 380},
            {"Trochilidae",          "/imagenes/Trochilidae.png",         950, 250}
        };
        
        for (Object[] ave : aves) {
            String nombre = (String) ave[0];
            String ruta = (String) ave[1];
            int x = (Integer) ave[2];
            int y = (Integer) ave[3];
            
            JPanel ficha = crearFichaCircular(nombre, ruta);
            ficha.setBounds(x, y, 150, 190); // Ancho 150, Alto 190 (incluye texto)
            panelCatalogo.add(ficha);
        }
        
        layeredPane.add(panelCatalogo, javax.swing.JLayeredPane.PALETTE_LAYER + 1); // Encima de todo

        setContentPane(layeredPane);

        // Listener para redimensionar
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = getWidth();
                int h = getHeight();
                panelFondo.setBounds(0, margenSuperior, w, h - margenSuperior);
                panelCatalogo.setBounds(0, margenSuperior, w, h - margenSuperior);
                if (jPanel4 != null) jPanel4.setBounds(0, 0, w, h);
                layeredPane.revalidate();
                layeredPane.repaint();
            }
        });

    } catch (Exception e) {
        System.err.println("Error cargando fondo: " + e.getMessage());
        e.printStackTrace();
    }
}

/**
 * Método auxiliar para crear fichas circulares
 */
private JPanel crearFichaCircular(String nombre, String rutaImagen) {
    JPanel ficha = new JPanel(new BorderLayout(0, 8));
    ficha.setOpaque(false);
    
    JPanel panelCirculo = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int d = Math.min(getWidth(), getHeight()) - 10;
            int x = (getWidth() - d) / 2;
            int y = (getHeight() - d) / 2;
            
            g2.setColor(new Color(173, 216, 230));
            g2.setStroke(new BasicStroke(6));
            g2.drawOval(x, y, d, d);
            
            Ellipse2D mask = new Ellipse2D.Double(x+3, y+3, d-6, d-6);
            g2.setClip(mask);
            
            try {
                URL url = getClass().getResource(rutaImagen);
                if (url != null) {
                    Image img = new ImageIcon(url).getImage();
                    g2.drawImage(img, x+3, y+3, d-6, d-6, this);
                }
            } catch (Exception ex) {
                g2.setColor(Color.LIGHT_GRAY);
                g2.fillOval(x+3, y+3, d-6, d-6);
            }
            
            g2.dispose();
        }
    };
    
    panelCirculo.setOpaque(false);
    panelCirculo.setPreferredSize(new Dimension(150, 150));
    
    JLabel lbl = new JLabel("<html><center>" + nombre + "</center></html>", SwingConstants.CENTER);
    lbl.setFont(new Font("Arial", Font.BOLD, 11));
    lbl.setForeground(new Color(40, 28, 25));
    
    ficha.add(panelCirculo, BorderLayout.CENTER);
    ficha.add(lbl, BorderLayout.SOUTH);
    
    return ficha;
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        menu = new javax.swing.JPanel();
        Mascotas = new javax.swing.JButton();
        biblio = new javax.swing.JButton();
        Adopciones = new javax.swing.JButton();
        Mascotas4 = new javax.swing.JButton();
        POLyPRIV = new javax.swing.JButton();
        contactos1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        panelPrincipal = new javax.swing.JLabel();

        jPanel1.setForeground(new java.awt.Color(224, 130, 122));
        jPanel1.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 317, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, java.awt.BorderLayout.LINE_START);

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TIER- CATALOGO DE AVES");
        setBackground(new java.awt.Color(255, 204, 204));
        setMinimumSize(new java.awt.Dimension(950, 600));
        setPreferredSize(new java.awt.Dimension(1150, 680));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setForeground(new java.awt.Color(255, 204, 204));
        jPanel4.setOpaque(false);

        menu.setBackground(new java.awt.Color(224, 130, 122));
        menu.setCursor(new java.awt.Cursor(java.awt.Cursor.MOVE_CURSOR));

        Mascotas.setBackground(new java.awt.Color(224, 130, 122));
        Mascotas.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        Mascotas.setForeground(new java.awt.Color(255, 255, 255));
        Mascotas.setActionCommand("Tu mascota ");
        Mascotas.setBorder(null);
        Mascotas.setBorderPainted(false);
        Mascotas.setContentAreaFilled(false);
        Mascotas.setFocusPainted(false);
        Mascotas.setLabel("Tu Mascota ");
        Mascotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MascotasActionPerformed(evt);
            }
        });

        biblio.setBackground(new java.awt.Color(224, 130, 122));
        biblio.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        biblio.setForeground(new java.awt.Color(255, 255, 255));
        biblio.setActionCommand("Tu mascota ");
        biblio.setBorder(null);
        biblio.setBorderPainted(false);
        biblio.setContentAreaFilled(false);
        biblio.setFocusPainted(false);
        biblio.setLabel("Biblioteca Animales");
        biblio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                biblioActionPerformed(evt);
            }
        });

        Adopciones.setBackground(new java.awt.Color(224, 130, 122));
        Adopciones.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        Adopciones.setForeground(new java.awt.Color(255, 255, 255));
        Adopciones.setActionCommand("Tu mascota ");
        Adopciones.setBorder(null);
        Adopciones.setBorderPainted(false);
        Adopciones.setContentAreaFilled(false);
        Adopciones.setFocusPainted(false);
        Adopciones.setLabel("Adopciones");
        Adopciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AdopcionesActionPerformed(evt);
            }
        });

        Mascotas4.setBackground(new java.awt.Color(224, 130, 122));
        Mascotas4.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        Mascotas4.setForeground(new java.awt.Color(255, 255, 255));
        Mascotas4.setActionCommand("Tu mascota ");
        Mascotas4.setBorder(null);
        Mascotas4.setBorderPainted(false);
        Mascotas4.setContentAreaFilled(false);
        Mascotas4.setFocusPainted(false);
        Mascotas4.setLabel("Redes Sociales");
        Mascotas4.setOpaque(true);
        Mascotas4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mascotas4ActionPerformed(evt);
            }
        });

        POLyPRIV.setBackground(new java.awt.Color(224, 130, 122));
        POLyPRIV.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        POLyPRIV.setForeground(new java.awt.Color(255, 255, 255));
        POLyPRIV.setActionCommand("Tu mascota ");
        POLyPRIV.setBorder(null);
        POLyPRIV.setBorderPainted(false);
        POLyPRIV.setContentAreaFilled(false);
        POLyPRIV.setFocusPainted(false);
        POLyPRIV.setLabel("Politica y Privacidad");
        POLyPRIV.setOpaque(true);
        POLyPRIV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                POLyPRIVActionPerformed(evt);
            }
        });

        contactos1.setBackground(new java.awt.Color(224, 130, 122));
        contactos1.setFont(new java.awt.Font("Rockwell Extra Bold", 0, 18)); // NOI18N
        contactos1.setForeground(new java.awt.Color(255, 255, 255));
        contactos1.setActionCommand("Tu mascota ");
        contactos1.setBorder(null);
        contactos1.setBorderPainted(false);
        contactos1.setContentAreaFilled(false);
        contactos1.setFocusPainted(false);
        contactos1.setLabel("Contactos");
        contactos1.setOpaque(true);
        contactos1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactos1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menuLayout = new javax.swing.GroupLayout(menu);
        menu.setLayout(menuLayout);
        menuLayout.setHorizontalGroup(
            menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(Mascotas)
                .addGap(67, 67, 67)
                .addComponent(Adopciones)
                .addGap(50, 50, 50)
                .addComponent(biblio)
                .addGap(71, 71, 71)
                .addComponent(Mascotas4)
                .addGap(59, 59, 59)
                .addComponent(contactos1)
                .addGap(91, 91, 91)
                .addComponent(POLyPRIV)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        menuLayout.setVerticalGroup(
            menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Mascotas)
                    .addComponent(Adopciones)
                    .addComponent(biblio)
                    .addComponent(Mascotas4)
                    .addComponent(POLyPRIV)
                    .addComponent(contactos1))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setBackground(new java.awt.Color(255, 204, 204));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/tierbla-removebg-preview.png"))); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel3)
                .addContainerGap(1044, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel3)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Trochilidae-removebg-preview.png"))); // NOI18N
        jLabel2.setText("jLabel2");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Amazonaauropalliata-removebg-preview.png"))); // NOI18N
        jLabel4.setText("jLabel2");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Araararauna-removebg-preview.png"))); // NOI18N
        jLabel5.setText("jLabel2");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Canariosilvestre-removebg-preview.png"))); // NOI18N
        jLabel6.setText("jLabel2");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Araambiguus-removebg-preview.png"))); // NOI18N
        jLabel7.setText("jLabel2");

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Rhytipternaholerythra-removebg-preview.png"))); // NOI18N
        jLabel8.setText("jLabel2");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(85, 85, 85)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(jLabel2)
                        .addGap(12, 198, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(229, 229, 229))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(115, 115, 115))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(163, 163, 163))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8))
                                .addGap(154, 154, 154))))))
        );

        panelPrincipal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/AVESFOND.png"))); // NOI18N
        panelPrincipal.setText("jLabel4");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(1336, 1336, 1336)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 1535, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 860, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void contactos1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactos1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contactos1ActionPerformed

    private void POLyPRIVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_POLyPRIVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_POLyPRIVActionPerformed

    private void Mascotas4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mascotas4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Mascotas4ActionPerformed

    private void AdopcionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdopcionesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AdopcionesActionPerformed

    private void biblioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_biblioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_biblioActionPerformed

    private void MascotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MascotasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MascotasActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AvesForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AvesForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AvesForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AvesForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AvesForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Adopciones;
    private javax.swing.JButton Mascotas;
    private javax.swing.JButton Mascotas4;
    private javax.swing.JButton POLyPRIV;
    private javax.swing.JButton biblio;
    private javax.swing.JButton contactos1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel menu;
    private javax.swing.JLabel panelPrincipal;
    // End of variables declaration//GEN-END:variables
}
