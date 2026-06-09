package main;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 * Tercera interfaz del proyecto.
 * Representa el panel de control y seguimiento de adopciones.
 */
public class PanelAdopciones extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblDetalle;
    private JTextArea areaNotas;
    private JCheckBox chkFormulario;
    private JCheckBox chkEntrevista;
    private JCheckBox chkVisita;
    private JCheckBox chkContrato;
    private int filaSeleccionada = -1;

    /**
     * Constructor: arma la ventana completa del panel.
     */
    public PanelAdopciones() {
        configurarVentana();
        crearMenuSuperior();
        crearComponentes();
        crearMenuEmergente();
    }

    /**
     * Configura el JFrame principal del panel de adopciones.
     */
    private void configurarVentana() {
        setTitle("TierLiebe - Panel de adopciones");
        setSize(900, 535);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    /**
     * Crea el menu de arriba con opciones basicas.
     */
    private void crearMenuSuperior() {
        JMenuBar barra = new JMenuBar();

        JMenu menu = new JMenu("Archivo");
        JMenuItem itemVolver = new JMenuItem("Volver al menu");
        JMenuItem itemSalir = new JMenuItem("Salir");

        itemVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });

        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        menu.add(itemVolver);
        menu.add(itemSalir);
        barra.add(menu);
        setJMenuBar(barra);
    }

    /**
     * Crea todos los componentes visibles de la ventana.
     */
    private void crearComponentes() {
        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(new Color(253, 238, 234));
        setContentPane(fondo);

        JLabel logo = new JLabel(ImagenUtil.cargar("/imagenes/logo_tier.png", 120, 42));
        logo.setBounds(10, 5, 120, 42);
        fondo.add(logo);

        JLabel titulo = new JLabel("Panel de control - Seguimiento de adopciones");
        titulo.setFont(Estilos.letraNegrita(24));
        titulo.setBounds(150, 8, 560, 38);
        fondo.add(titulo);

        crearBarraHerramientas(fondo);
        crearTarjetasResumen(fondo);
        crearTabla(fondo);
        crearPanelDetalle(fondo);
    }

    /**
     * Crea una JToolBar con botones de accion rapida.
     */
    private void crearBarraHerramientas(JPanel fondo) {
        JToolBar barra = new JToolBar();
        barra.setFloatable(false);
        barra.setBounds(10, 52, 860, 35);
        fondo.add(barra);

        JButton btnNuevo = new JButton("Nueva solicitud");
        JButton btnAvanzar = new JButton("Avanzar etapa");
        JButton btnVolver = new JButton("Volver");

        barra.add(btnNuevo);
        barra.add(btnAvanzar);
        barra.add(btnVolver);

        btnNuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirDialogoNuevaSolicitud();
            }
        });

        btnAvanzar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                avanzarEtapa();
            }
        });

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlMenu();
            }
        });
    }

    /**
     * Crea las tarjetas de resumen superiores.
     */
    private void crearTarjetasResumen(JPanel fondo) {
        crearTarjeta(fondo, "Nuevas Solicitudes", "42", 15, 98, Estilos.CELESTE);
        crearTarjeta(fondo, "En Revision", "18", 185, 98, Estilos.BEIGE);
        crearTarjeta(fondo, "Adopciones Finalizadas", "120", 355, 98, Estilos.ROSADO_CLARO);
        crearTarjeta(fondo, "Casos Urgentes", "7", 525, 98, new Color(221, 145, 63));
    }

    /**
     * Crea una tarjeta pequeña con titulo y numero.
     */
    private void crearTarjeta(JPanel fondo, String titulo, String numero, int x, int y, Color color) {
        PanelRedondo tarjeta = new PanelRedondo(color, 25);
        tarjeta.setBounds(x, y, 155, 85);
        fondo.add(tarjeta);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.letraNegrita(12));
        lblTitulo.setBounds(5, 10, 145, 20);
        tarjeta.add(lblTitulo);

        JLabel lblNumero = new JLabel(numero, SwingConstants.CENTER);
        lblNumero.setFont(Estilos.letraNegrita(26));
        lblNumero.setBounds(5, 32, 145, 35);
        tarjeta.add(lblNumero);
    }

    /**
     * Crea el registro de adopciones usando JTable y JScrollPane.
     */
    private void crearTabla(JPanel fondo) {
        JLabel tituloTabla = new JLabel("Registro de adopciones");
        tituloTabla.setFont(Estilos.letraNegrita(20));
        tituloTabla.setBounds(15, 195, 300, 30);
        fondo.add(tituloTabla);

        String[] columnas = {"ID", "Mascota", "Adoptante", "Fecha", "Estado"};
        modelo = new DefaultTableModel(columnas, 0);
        modelo.addRow(new Object[]{"101", "Luna (Gata)", "Lucia Ramos", "12/05/2026", "Pendiente"});
        modelo.addRow(new Object[]{"102", "Bobby (Perro)", "Juan Perez", "18/05/2026", "Aprobado"});
        modelo.addRow(new Object[]{"103", "Blanquito (Conejo)", "Roberto Duran", "14/05/2026", "Entrevista agendada"});
        modelo.addRow(new Object[]{"104", "Max (Perro)", "Sofia Diaz", "08/05/2026", "Finalizada"});
        modelo.addRow(new Object[]{"105", "Sereno (Gato)", "Carmen Ruiz", "11/05/2026", "Revision documental"});

        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(Estilos.letra(12));
        tabla.getTableHeader().setFont(Estilos.letraNegrita(12));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(15, 230, 640, 220);
        fondo.add(scroll);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDetalleSeleccionado();
            }
        });
    }

    /**
     * Crea el panel derecho donde se ven detalles y checklist.
     */
    private void crearPanelDetalle(JPanel fondo) {
        PanelRedondo panel = new PanelRedondo(Color.WHITE, 18);
        panel.setBounds(670, 98, 200, 352);
        fondo.add(panel);

        JLabel titulo = new JLabel("Detalles de adopcion");
        titulo.setFont(Estilos.letraNegrita(15));
        titulo.setBounds(12, 10, 170, 24);
        panel.add(titulo);

        lblDetalle = new JLabel("Selecciona una fila");
        lblDetalle.setFont(Estilos.letra(12));
        lblDetalle.setBounds(12, 38, 175, 45);
        panel.add(lblDetalle);

        JLabel tituloLinea = new JLabel("Timeline");
        tituloLinea.setFont(Estilos.letraNegrita(14));
        tituloLinea.setBounds(12, 90, 170, 22);
        panel.add(tituloLinea);

        chkFormulario = new JCheckBox("Formulario recibido");
        chkEntrevista = new JCheckBox("Entrevista telefonica");
        chkVisita = new JCheckBox("Visita domiciliaria");
        chkContrato = new JCheckBox("Contrato y entrega");

        chkFormulario.setBounds(12, 118, 175, 22);
        chkEntrevista.setBounds(12, 145, 175, 22);
        chkVisita.setBounds(12, 172, 175, 22);
        chkContrato.setBounds(12, 199, 175, 22);

        panel.add(chkFormulario);
        panel.add(chkEntrevista);
        panel.add(chkVisita);
        panel.add(chkContrato);

        JLabel lblNotas = new JLabel("Notas");
        lblNotas.setFont(Estilos.letraNegrita(14));
        lblNotas.setBounds(12, 228, 100, 22);
        panel.add(lblNotas);

        areaNotas = new JTextArea("Observaciones:\nSelecciona una adopcion para ver o editar notas.");
        areaNotas.setLineWrap(true);
        areaNotas.setWrapStyleWord(true);
        areaNotas.setFont(Estilos.letra(11));
        JScrollPane scrollNotas = new JScrollPane(areaNotas);
        scrollNotas.setBounds(12, 253, 175, 55);
        panel.add(scrollNotas);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(12, 315, 85, 28);
        panel.add(btnGuardar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(102, 315, 85, 28);
        panel.add(btnLimpiar);

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(PanelAdopciones.this,
                        "Datos guardados de forma visual en la interfaz.");
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarChecklist();
            }
        });
    }

    /**
     * Crea un JPopupMenu para usar clic derecho sobre la tabla.
     */
    private void crearMenuEmergente() {
        JPopupMenu popup = new JPopupMenu();
        JMenuItem itemAprobar = new JMenuItem("Marcar como aprobado");
        JMenuItem itemPendiente = new JMenuItem("Marcar como pendiente");

        popup.add(itemAprobar);
        popup.add(itemPendiente);
        tabla.setComponentPopupMenu(popup);

        itemAprobar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEstado("Aprobado");
            }
        });

        itemPendiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEstado("Pendiente");
            }
        });
    }

    /**
     * Muestra los datos de la fila seleccionada en el panel derecho.
     */
    private void mostrarDetalleSeleccionado() {
        filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada >= 0) {
            String id = tabla.getValueAt(filaSeleccionada, 0).toString();
            String mascota = tabla.getValueAt(filaSeleccionada, 1).toString();
            String adoptante = tabla.getValueAt(filaSeleccionada, 2).toString();
            String estado = tabla.getValueAt(filaSeleccionada, 4).toString();

            lblDetalle.setText("<html>ID: " + id + "<br>" + mascota + "<br>" + adoptante + "</html>");
            areaNotas.setText("Observaciones:\nEstado actual: " + estado + "\nAdoptante: " + adoptante);
            marcarChecklistPorEstado(estado);
        }
    }

    /**
     * Marca algunas casillas dependiendo del estado de la tabla.
     */
    private void marcarChecklistPorEstado(String estado) {
        limpiarChecklist();
        chkFormulario.setSelected(true);

        if (estado.equalsIgnoreCase("Entrevista agendada") || estado.equalsIgnoreCase("Aprobado")
                || estado.equalsIgnoreCase("Finalizada")) {
            chkEntrevista.setSelected(true);
        }

        if (estado.equalsIgnoreCase("Aprobado") || estado.equalsIgnoreCase("Finalizada")) {
            chkVisita.setSelected(true);
        }

        if (estado.equalsIgnoreCase("Finalizada")) {
            chkContrato.setSelected(true);
        }
    }

    /**
     * Desmarca todos los JCheckBox del detalle.
     */
    private void limpiarChecklist() {
        chkFormulario.setSelected(false);
        chkEntrevista.setSelected(false);
        chkVisita.setSelected(false);
        chkContrato.setSelected(false);
    }

    /**
     * Cambia el estado de la fila seleccionada.
     */
    private void cambiarEstado(String estado) {
        filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Primero selecciona una fila.");
            return;
        }
        modelo.setValueAt(estado, filaSeleccionada, 4);
        mostrarDetalleSeleccionado();
    }

    /**
     * Avanza el estado de una adopcion de manera sencilla.
     */
    private void avanzarEtapa() {
        filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una adopcion para avanzar.");
            return;
        }

        String estado = tabla.getValueAt(filaSeleccionada, 4).toString();
        String nuevoEstado;

        if (estado.equalsIgnoreCase("Pendiente")) {
            nuevoEstado = "Entrevista agendada";
        } else if (estado.equalsIgnoreCase("Entrevista agendada") || estado.equalsIgnoreCase("Revision documental")) {
            nuevoEstado = "Aprobado";
        } else if (estado.equalsIgnoreCase("Aprobado")) {
            nuevoEstado = "Finalizada";
        } else {
            nuevoEstado = estado;
        }

        modelo.setValueAt(nuevoEstado, filaSeleccionada, 4);
        mostrarDetalleSeleccionado();
    }

    /**
     * Abre un cuadro para registrar una nueva solicitud de adopcion.
     */
    private void abrirDialogoNuevaSolicitud() {
        javax.swing.JDialog dialogo = new javax.swing.JDialog(this, "Nueva solicitud", true);
        dialogo.setSize(370, 300);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(null);

        JLabel lblMascota = new JLabel("Mascota:");
        lblMascota.setBounds(20, 25, 90, 25);
        dialogo.add(lblMascota);

        JTextField txtMascota = new JTextField();
        txtMascota.setBounds(115, 25, 210, 25);
        dialogo.add(txtMascota);

        JLabel lblAdoptante = new JLabel("Adoptante:");
        lblAdoptante.setBounds(20, 60, 90, 25);
        dialogo.add(lblAdoptante);

        JTextField txtAdoptante = new JTextField();
        txtAdoptante.setBounds(115, 60, 210, 25);
        dialogo.add(txtAdoptante);

        JLabel lblDia = new JLabel("Dia:");
        lblDia.setBounds(20, 95, 90, 25);
        dialogo.add(lblDia);

        JSpinner spDia = new JSpinner(new SpinnerNumberModel(1, 1, 31, 1));
        spDia.setBounds(115, 95, 65, 25);
        dialogo.add(spDia);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(20, 130, 90, 25);
        dialogo.add(lblTipo);

        JRadioButton rbNormal = new JRadioButton("Normal", true);
        JRadioButton rbUrgente = new JRadioButton("Urgente");
        rbNormal.setBounds(115, 130, 85, 25);
        rbUrgente.setBounds(205, 130, 90, 25);
        dialogo.add(rbNormal);
        dialogo.add(rbUrgente);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbNormal);
        grupo.add(rbUrgente);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(115, 190, 95, 30);
        dialogo.add(btnAgregar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(220, 190, 95, 30);
        dialogo.add(btnCancelar);

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarSolicitud(txtMascota.getText(), txtAdoptante.getText(), spDia.getValue().toString(), rbUrgente.isSelected());
                dialogo.dispose();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialogo.dispose();
            }
        });

        dialogo.setVisible(true);
    }

    /**
     * Agrega una fila nueva al JTable.
     */
    private void agregarSolicitud(String mascota, String adoptante, String dia, boolean urgente) {
        if (mascota.trim().isEmpty() || adoptante.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe mascota y adoptante.");
            return;
        }

        int id = 101 + modelo.getRowCount();
        String estado = urgente ? "Revision urgente" : "Pendiente";
        modelo.addRow(new Object[]{id, mascota, adoptante, dia + "/06/2026", estado});
    }

    /**
     * Cierra esta ventana y llama nuevamente al menu de animales.
     */
    private void volverAlMenu() {
        MenuAnimales menu = new MenuAnimales();
        menu.setVisible(true);
        dispose();
    }
}
