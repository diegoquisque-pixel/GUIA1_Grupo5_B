/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author kewin
 */
public class Editar extends javax.swing.JFrame {

    private seguimiento ventanaSeguimiento;
    private CRUDSeguimiento crud = new CRUDSeguimiento();

    /**
     * Creates new form Editar
     */
    public Editar() {
        this(null);
    }

    public Editar(seguimiento ventanaSeguimiento) {
        this.ventanaSeguimiento = ventanaSeguimiento;
        initComponents();
        configurarBotones();
    }

    private void configurarBotones() {
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarRegistro();
            }
        });

        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarRegistro();
            }
        });

        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarRegistro();
            }
        });
    }

    private void agregarRegistro() {
        try {
            if (ventanaSeguimiento == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Abra esta ventana desde el botón PERSONALIZAR.");
                return;
            }

            SeguimientoRegistro r = ventanaSeguimiento.obtenerDatosPantalla();

            if (r.getEspecie() == null || r.getEspecie().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Debe ingresar la especie antes de guardar.");
                return;
            }

            int id = crud.agregar(r);
            r.setId(id);

            ventanaSeguimiento.limpiarCampos();

            javax.swing.JOptionPane.showMessageDialog(this,
                    "Registro agregado correctamente. ID: " + id + "\n\n");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
        }
    }

    private void buscarRegistro() {
        try {
            Integer id = pedirId("Buscar seguimiento");
            if (id == null) {
                return;
            }

            SeguimientoRegistro r = crud.buscar(id);
            if (r == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "No existe un registro con el ID " + id);
                return;
            }

            if (ventanaSeguimiento != null) {
                ventanaSeguimiento.cargarDatosPantalla(r);
            }

            mostrarRegistro(r);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private void modificarRegistro() {
        try {
            if (ventanaSeguimiento == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Abra esta ventana desde el botón PERSONALIZAR.");
                return;
            }

            Integer id = pedirId("Modificar seguimiento");
            if (id == null) {
                return;
            }

            SeguimientoRegistro existente = crud.buscar(id);
            if (existente == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "No existe un registro con el ID " + id);
                return;
            }

            SeguimientoRegistro r = ventanaSeguimiento.obtenerDatosPantalla();
            if (r.getEspecie() == null || r.getEspecie().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Debe ingresar la especie antes de modificar.");
                return;
            }

            r.setId(id);
            boolean modificado = crud.modificar(r);

            if (modificado) {
                ventanaSeguimiento.limpiarCampos();
                javax.swing.JOptionPane.showMessageDialog(this,"Registro modificado correctamente.\n\n");
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "No se pudo modificar el registro.");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al modificar: " + e.getMessage());
        }
    }

    private void eliminarRegistro() {
        try {
            Integer id = pedirId("Eliminar seguimiento");
            if (id == null) {
                return;
            }

            int opcion = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "¿Seguro que desea eliminar el registro ID " + id + "?",
                    "Confirmar eliminación",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (opcion != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            boolean eliminado = crud.eliminar(id);
            if (eliminado) {
                if (ventanaSeguimiento != null) {
                    ventanaSeguimiento.limpiarCampos();
                }
                javax.swing.JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "No existe un registro con el ID " + id);
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private Integer pedirId(String titulo) {
        String valor = javax.swing.JOptionPane.showInputDialog(this, "Ingrese el ID:", titulo, javax.swing.JOptionPane.QUESTION_MESSAGE);
        if (valor == null || valor.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "El ID debe ser un número entero.");
            return null;
        }
    }

    private String valor(String texto) {
        return texto == null ? "" : texto;
    }

    private void mostrarRegistro(SeguimientoRegistro r) {
        String mensaje = "ID: " + r.getId()
                + "\nEspecie: " + valor(r.getEspecie())
                + "\nRaza: " + valor(r.getRaza())
                + "\nEdad: " + valor(r.getEdad())
                + "\nPeso: " + valor(r.getPeso())
                + "\nPersonalidad: " + valor(r.getPersonalidad())
                + "\nPuede comer: " + valor(r.getPuedeComer())
                + "\nNo le des: " + valor(r.getNoLeDes())
                + "\nRaciones: " + valor(r.getRaciones())
                + "\nRecordatorio comida: " + valor(r.getRecordatorioComida())
                + "\nRecordatorio paseo/juego: " + valor(r.getRecordatorioPaseoJuego())
                + "\nRecordatorio vacunas: " + valor(r.getRecordatorioVacunas());
        javax.swing.JOptionPane.showMessageDialog(this, mensaje, "Datos encontrados", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(232, 142, 140));

        jButton1.setBackground(new java.awt.Color(253, 238, 235));
        jButton1.setFont(new java.awt.Font("Hey Comic", 0, 12)); // NOI18N
        jButton1.setText("AGREGAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(253, 238, 235));
        jButton3.setFont(new java.awt.Font("Hey Comic", 0, 12)); // NOI18N
        jButton3.setText("BUSCAR");

        jButton4.setBackground(new java.awt.Color(253, 238, 235));
        jButton4.setFont(new java.awt.Font("Hey Comic", 0, 12)); // NOI18N
        jButton4.setText("MODIFICAR");
        jButton4.setToolTipText("");

        jButton5.setBackground(new java.awt.Color(253, 238, 235));
        jButton5.setFont(new java.awt.Font("Hey Comic", 0, 12)); // NOI18N
        jButton5.setText("ELIMINAR");

        jButton6.setBackground(new java.awt.Color(253, 238, 235));
        jButton6.setFont(new java.awt.Font("Hey Comic", 0, 12)); // NOI18N
        jButton6.setText("REGRESAR");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton6)
                    .addComponent(jButton5)
                    .addComponent(jButton4)
                    .addComponent(jButton3)
                    .addComponent(jButton1))
                .addContainerGap(261, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jButton1)
                .addGap(29, 29, 29)
                .addComponent(jButton3)
                .addGap(31, 31, 31)
                .addComponent(jButton4)
                .addGap(29, 29, 29)
                .addComponent(jButton5)
                .addGap(33, 33, 33)
                .addComponent(jButton6)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        agregarRegistro();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        if (ventanaSeguimiento != null) {
            ventanaSeguimiento.setVisible(true);
        } else {
            seguimiento ventana = new seguimiento();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        }
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed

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
            java.util.logging.Logger.getLogger(Editar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Editar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Editar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Editar.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Editar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
