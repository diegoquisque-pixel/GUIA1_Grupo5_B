package main;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/** Modulo administrativo con CRUD de especies y revision de datos guardados por usuarios. */
public class AdminDashboard extends JFrame {
    private UsuarioSesion usuario;
    private EspecieDAO especieDAO = new EspecieDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private MascotaDAO mascotaDAO = new MascotaDAO();
    private SolicitudDAO solicitudDAO = new SolicitudDAO();
    private HistorialDAO historialDAO = new HistorialDAO();

    private JTable tablaEspecies;
    private JTextField txtId;
    private JComboBox<String> cboCategoria;
    private JTextField txtNombre;
    private JTextField txtHabitat;
    private JTextField txtAlimentacion;
    private JTextField txtImagen;
    private JComboBox<String> cboEstado;
    private JTextArea txtDescripcion;
    private JTextArea txtCuidados;

    private JTable tablaUsuarios;
    private JTable tablaMascotas;
    private JTable tablaSolicitudes;
    private JTable tablaHistorial;

    public AdminDashboard(UsuarioSesion usuario) {
        this.usuario = usuario;
        configurarVentana();
        crearComponentes();
        cargarTodo();
    }

    private void configurarVentana() {
        setTitle("TierLiebe - Administrador CRUD");
        setSize(1100, 690);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void crearComponentes() {
        JPanel fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JLabel titulo = new JLabel("Modulo administrativo - CRUD y seguimiento", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(25));
        titulo.setBounds(200, 10, 680, 35);
        fondo.add(titulo);

        JLabel sub = new JLabel("Admin: " + usuario.getNombre(), SwingConstants.CENTER);
        sub.setBounds(300, 45, 480, 25);
        fondo.add(sub);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(20, 80, 1045, 520);
        fondo.add(tabs);

        tabs.add("CRUD Especies", crearTabCrud());
        tabs.add("Usuarios registrados", crearPanelTabla("Usuarios", 0));
        tabs.add("Mascotas de usuarios", crearPanelTabla("Mascotas registradas", 1));
        tabs.add("Solicitudes", crearPanelSolicitudes());
        tabs.add("Historial", crearPanelTabla("Acciones realizadas", 3));

        JButton btnActualizar = new JButton("Actualizar tablas");
        btnActualizar.setBounds(755, 610, 150, 35);
        Estilos.aplicarBotonPrincipal(btnActualizar);
        fondo.add(btnActualizar);

        JButton btnVolver = new JButton("Volver al menu");
        btnVolver.setBounds(920, 610, 145, 35);
        Estilos.aplicarBotonPeligro(btnVolver);
        fondo.add(btnVolver);

        btnActualizar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { cargarTodo(); } });
        btnVolver.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new MenuPrincipal(usuario).setVisible(true);
                dispose();
            }
        });
    }

    private JPanel crearTabCrud() {
        JPanel panel = new JPanel();
        Estilos.aplicarFondo(panel);

        tablaEspecies = new JTable();
        Estilos.aplicarTabla(tablaEspecies);
        JScrollPane scroll = new JScrollPane(tablaEspecies);
        scroll.setBounds(15, 20, 1000, 190);
        panel.add(scroll);

        JLabel lblId = new JLabel("ID:"); lblId.setBounds(20, 230, 90, 25); panel.add(lblId);
        txtId = new JTextField(); txtId.setEditable(false); txtId.setBounds(120, 230, 80, 26); Estilos.aplicarCampo(txtId); panel.add(txtId);

        JLabel lblCat = new JLabel("Categoria:"); lblCat.setBounds(220, 230, 90, 25); panel.add(lblCat);
        cboCategoria = new JComboBox<String>(new String[]{"MARINO", "ANFIBIO", "MAMIFERO", "AVE", "REPTIL"}); cboCategoria.setBounds(315, 230, 130, 26); panel.add(cboCategoria);

        JLabel lblEstado = new JLabel("Estado:"); lblEstado.setBounds(465, 230, 80, 25); panel.add(lblEstado);
        cboEstado = new JComboBox<String>(new String[]{"DISPONIBLE", "NO DISPONIBLE"}); cboEstado.setBounds(545, 230, 150, 26); panel.add(cboEstado);

        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setBounds(20, 270, 90, 25); panel.add(lblNombre);
        txtNombre = new JTextField(); txtNombre.setBounds(120, 270, 220, 26); Estilos.aplicarCampo(txtNombre); panel.add(txtNombre);

        JLabel lblHabitat = new JLabel("Habitat:"); lblHabitat.setBounds(360, 270, 80, 25); panel.add(lblHabitat);
        txtHabitat = new JTextField(); txtHabitat.setBounds(445, 270, 250, 26); Estilos.aplicarCampo(txtHabitat); panel.add(txtHabitat);

        JLabel lblAlim = new JLabel("Alimentacion:"); lblAlim.setBounds(20, 310, 95, 25); panel.add(lblAlim);
        txtAlimentacion = new JTextField(); txtAlimentacion.setBounds(120, 310, 220, 26); Estilos.aplicarCampo(txtAlimentacion); panel.add(txtAlimentacion);

        JLabel lblImagen = new JLabel("Imagen:"); lblImagen.setBounds(360, 310, 80, 25); panel.add(lblImagen);
        txtImagen = new JTextField(); txtImagen.setBounds(445, 310, 250, 26); Estilos.aplicarCampo(txtImagen); panel.add(txtImagen);

        JLabel lblDesc = new JLabel("Descripcion:"); lblDesc.setBounds(720, 230, 100, 25); panel.add(lblDesc);
        txtDescripcion = new JTextArea(); txtDescripcion.setLineWrap(true); txtDescripcion.setWrapStyleWord(true); txtDescripcion.setFont(Estilos.letra(12));
        JScrollPane scrollDesc = new JScrollPane(txtDescripcion); scrollDesc.setBounds(720, 260, 295, 75); panel.add(scrollDesc);

        JLabel lblCuid = new JLabel("Cuidados:"); lblCuid.setBounds(720, 345, 100, 25); panel.add(lblCuid);
        txtCuidados = new JTextArea(); txtCuidados.setLineWrap(true); txtCuidados.setWrapStyleWord(true); txtCuidados.setFont(Estilos.letra(12));
        JScrollPane scrollCuid = new JScrollPane(txtCuidados); scrollCuid.setBounds(720, 375, 295, 70); panel.add(scrollCuid);

        JButton btnNuevo = new JButton("Nuevo"); btnNuevo.setBounds(120, 380, 100, 35); Estilos.aplicarBotonSecundario(btnNuevo); panel.add(btnNuevo);
        JButton btnCrear = new JButton("Crear"); btnCrear.setBounds(235, 380, 100, 35); Estilos.aplicarBotonPrincipal(btnCrear); panel.add(btnCrear);
        JButton btnActualizar = new JButton("Actualizar"); btnActualizar.setBounds(350, 380, 110, 35); Estilos.aplicarBotonPrincipal(btnActualizar); panel.add(btnActualizar);
        JButton btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(475, 380, 100, 35); Estilos.aplicarBotonPeligro(btnEliminar); panel.add(btnEliminar);

        JLabel ayuda = new JLabel("El CRUD modifica la tabla especie directamente en MySQL.");
        ayuda.setBounds(120, 430, 520, 25); ayuda.setFont(Estilos.letra(13)); panel.add(ayuda);

        tablaEspecies.getSelectionModel().addListSelectionListener(e -> seleccionarEspecie());
        btnNuevo.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { limpiarEspecie(); } });
        btnCrear.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { crearEspecie(); } });
        btnActualizar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { actualizarEspecie(); } });
        btnEliminar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { eliminarEspecie(); } });

        return panel;
    }

    private JPanel crearPanelTabla(String titulo, int tipo) {
        JPanel panel = new JPanel();
        Estilos.aplicarFondo(panel);
        JLabel lbl = new JLabel(titulo, SwingConstants.CENTER);
        lbl.setFont(Estilos.letraNegrita(20));
        lbl.setBounds(0, 15, 1020, 30);
        panel.add(lbl);
        JTable tabla = new JTable();
        Estilos.aplicarTabla(tabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(25, 60, 980, 390);
        panel.add(scroll);
        if (tipo == 0) tablaUsuarios = tabla;
        if (tipo == 1) tablaMascotas = tabla;
        if (tipo == 3) tablaHistorial = tabla;
        return panel;
    }

    private JPanel crearPanelSolicitudes() {
        JPanel panel = crearPanelTabla("Solicitudes de adopcion", 2);
        tablaSolicitudes = (JTable) ((JScrollPane) panel.getComponent(1)).getViewport().getView();

        JButton btnPendiente = new JButton("Marcar pendiente"); btnPendiente.setBounds(290, 455, 150, 35); Estilos.aplicarBotonSecundario(btnPendiente); panel.add(btnPendiente);
        JButton btnAprobada = new JButton("Aprobar"); btnAprobada.setBounds(455, 455, 110, 35); Estilos.aplicarBotonPrincipal(btnAprobada); panel.add(btnAprobada);
        JButton btnRechazada = new JButton("Rechazar"); btnRechazada.setBounds(580, 455, 110, 35); Estilos.aplicarBotonPeligro(btnRechazada); panel.add(btnRechazada);

        btnPendiente.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { cambiarEstadoSolicitud("PENDIENTE"); } });
        btnAprobada.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { cambiarEstadoSolicitud("APROBADA"); } });
        btnRechazada.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { cambiarEstadoSolicitud("RECHAZADA"); } });
        return panel;
    }

    private void cargarTodo() {
        try {
            tablaEspecies.setModel(especieDAO.listar()); Estilos.aplicarTabla(tablaEspecies);
            if (tablaUsuarios != null) { tablaUsuarios.setModel(usuarioDAO.listar()); Estilos.aplicarTabla(tablaUsuarios); }
            if (tablaMascotas != null) { tablaMascotas.setModel(mascotaDAO.listarTodo()); Estilos.aplicarTabla(tablaMascotas); }
            if (tablaSolicitudes != null) { tablaSolicitudes.setModel(solicitudDAO.listarTodo()); Estilos.aplicarTabla(tablaSolicitudes); }
            if (tablaHistorial != null) { tablaHistorial.setModel(historialDAO.listarTodo()); Estilos.aplicarTabla(tablaHistorial); }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar datos.\n" + ex.getMessage());
        }
    }

    private void seleccionarEspecie() {
        int fila = tablaEspecies.getSelectedRow();
        if (fila < 0 || tablaEspecies.getValueAt(fila, 0) == null) return;
        txtId.setText(tablaEspecies.getValueAt(fila, 0).toString());
        cboCategoria.setSelectedItem(tablaEspecies.getValueAt(fila, 1).toString());
        txtNombre.setText(tablaEspecies.getValueAt(fila, 2).toString());
        txtHabitat.setText(tablaEspecies.getValueAt(fila, 3).toString());
        txtAlimentacion.setText(tablaEspecies.getValueAt(fila, 4).toString());
        cboEstado.setSelectedItem(tablaEspecies.getValueAt(fila, 5).toString());
        txtDescripcion.setText("");
        txtCuidados.setText("");
        txtImagen.setText("");
    }

    private boolean validarEspecie() {
        if (txtNombre.getText().trim().isEmpty() || txtHabitat.getText().trim().isEmpty()
                || txtAlimentacion.getText().trim().isEmpty() || txtDescripcion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete nombre, habitat, alimentacion y descripcion.");
            return false;
        }
        return true;
    }

    private void crearEspecie() {
        if (!validarEspecie()) return;
        try {
            especieDAO.insertar(cboCategoria.getSelectedItem().toString(), txtNombre.getText().trim(), txtDescripcion.getText().trim(), txtHabitat.getText().trim(), txtAlimentacion.getText().trim(), txtCuidados.getText().trim(), txtImagen.getText().trim(), cboEstado.getSelectedItem().toString());
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CRUD_CREAR_ESPECIE", "Admin creo especie: " + txtNombre.getText().trim());
            limpiarEspecie(); cargarTodo();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al crear.\n" + ex.getMessage()); }
    }

    private void actualizarEspecie() {
        if (txtId.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione una especie."); return; }
        if (!validarEspecie()) return;
        try {
            especieDAO.actualizar(Integer.parseInt(txtId.getText()), cboCategoria.getSelectedItem().toString(), txtNombre.getText().trim(), txtDescripcion.getText().trim(), txtHabitat.getText().trim(), txtAlimentacion.getText().trim(), txtCuidados.getText().trim(), txtImagen.getText().trim(), cboEstado.getSelectedItem().toString());
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CRUD_ACTUALIZAR_ESPECIE", "Admin actualizo especie ID: " + txtId.getText());
            limpiarEspecie(); cargarTodo();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al actualizar.\n" + ex.getMessage()); }
    }

    private void eliminarEspecie() {
        if (txtId.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione una especie."); return; }
        if (JOptionPane.showConfirmDialog(this, "Eliminar especie seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            especieDAO.eliminar(Integer.parseInt(txtId.getText()));
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CRUD_ELIMINAR_ESPECIE", "Admin elimino especie ID: " + txtId.getText());
            limpiarEspecie(); cargarTodo();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar si tiene mascotas o solicitudes relacionadas.\n" + ex.getMessage());
        }
    }

    private void limpiarEspecie() {
        txtId.setText(""); txtNombre.setText(""); txtHabitat.setText(""); txtAlimentacion.setText(""); txtImagen.setText(""); txtDescripcion.setText(""); txtCuidados.setText("");
        cboCategoria.setSelectedIndex(0); cboEstado.setSelectedIndex(0); tablaEspecies.clearSelection();
    }

    private void cambiarEstadoSolicitud(String estado) {
        int fila = tablaSolicitudes.getSelectedRow();
        if (fila < 0) { JOptionPane.showMessageDialog(this, "Seleccione una solicitud."); return; }
        int id = Integer.parseInt(tablaSolicitudes.getValueAt(fila, 0).toString());
        try {
            solicitudDAO.cambiarEstado(id, estado);
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CAMBIAR_SOLICITUD", "Admin cambio solicitud " + id + " a " + estado);
            cargarTodo();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al cambiar estado.\n" + ex.getMessage()); }
    }
}
