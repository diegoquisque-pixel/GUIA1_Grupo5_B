package main;

import java.awt.Color;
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
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

/**
 * Interfaz del usuario normal.
 * Todo lo que registra el usuario se guarda en MySQL.
 */
public class UsuarioDashboard extends JFrame {
    private UsuarioSesion usuario;
    private MascotaDAO mascotaDAO = new MascotaDAO();
    private SolicitudDAO solicitudDAO = new SolicitudDAO();
    private EspecieDAO especieDAO = new EspecieDAO();
    private JTable tablaMascotas;
    private JTable tablaSolicitudes;
    private JTextField txtIdMascota;
    private JTextField txtNombreMascota;
    private JTextField txtTipoAnimal;
    private JSpinner spEdad;
    private JTextArea txtNotas;
    private JComboBox<ItemCombo> cboEspecieMascota;
    private JComboBox<ItemCombo> cboEspecieSolicitud;
    private JTextArea txtMotivo;
    private JTextArea txtExperiencia;

    public UsuarioDashboard(UsuarioSesion usuario) {
        this.usuario = usuario;
        configurarVentana();
        crearComponentes();
        cargarCombos();
        cargarTablas();
    }

    private void configurarVentana() {
        setTitle("TierLiebe - Usuario");
        setSize(1030, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void crearComponentes() {
        JPanel fondo = new JPanel();
        Estilos.aplicarFondo(fondo);
        setContentPane(fondo);

        JLabel titulo = new JLabel("Panel del usuario - datos guardados en MySQL", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(25));
        titulo.setBounds(180, 10, 650, 35);
        fondo.add(titulo);

        JLabel lblSesion = new JLabel("Usuario: " + usuario.getNombre() + " | " + usuario.getCorreo(), SwingConstants.CENTER);
        lblSesion.setBounds(230, 45, 550, 24);
        lblSesion.setFont(Estilos.letra(13));
        fondo.add(lblSesion);

        crearPanelMascotas(fondo);
        crearPanelSolicitudes(fondo);

        JButton btnVolver = new JButton("Volver al menu");
        btnVolver.setBounds(20, 565, 140, 35);
        Estilos.aplicarBotonPeligro(btnVolver);
        fondo.add(btnVolver);
        btnVolver.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) {
                new MenuPrincipal(usuario).setVisible(true);
                dispose();
            }
        });
    }

    private void crearPanelMascotas(JPanel fondo) {
        JPanel panel = new JPanel();
        Estilos.aplicarPanel(panel);
        panel.setBounds(20, 85, 480, 465);
        fondo.add(panel);

        JLabel titulo = new JLabel("Mis mascotas registradas", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(19));
        titulo.setBounds(0, 10, 480, 28);
        panel.add(titulo);

        tablaMascotas = new JTable();
        Estilos.aplicarTabla(tablaMascotas);
        JScrollPane scroll = new JScrollPane(tablaMascotas);
        scroll.setBounds(15, 45, 450, 145);
        panel.add(scroll);

        JLabel lblId = new JLabel("ID:"); lblId.setBounds(20, 205, 70, 22); panel.add(lblId);
        txtIdMascota = new JTextField(); txtIdMascota.setBounds(120, 205, 70, 25); txtIdMascota.setEditable(false); Estilos.aplicarCampo(txtIdMascota); panel.add(txtIdMascota);

        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setBounds(20, 238, 85, 22); panel.add(lblNombre);
        txtNombreMascota = new JTextField(); txtNombreMascota.setBounds(120, 238, 150, 25); Estilos.aplicarCampo(txtNombreMascota); panel.add(txtNombreMascota);

        JLabel lblTipo = new JLabel("Tipo:"); lblTipo.setBounds(20, 271, 85, 22); panel.add(lblTipo);
        txtTipoAnimal = new JTextField(); txtTipoAnimal.setBounds(120, 271, 150, 25); Estilos.aplicarCampo(txtTipoAnimal); panel.add(txtTipoAnimal);

        JLabel lblEdad = new JLabel("Edad:"); lblEdad.setBounds(290, 238, 85, 22); panel.add(lblEdad);
        spEdad = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1)); spEdad.setBounds(350, 238, 80, 25); panel.add(spEdad);

        JLabel lblEspecie = new JLabel("Especie:"); lblEspecie.setBounds(290, 271, 85, 22); panel.add(lblEspecie);
        cboEspecieMascota = new JComboBox<ItemCombo>(); cboEspecieMascota.setBounds(350, 271, 110, 25); panel.add(cboEspecieMascota);

        JLabel lblNotas = new JLabel("Notas:"); lblNotas.setBounds(20, 305, 85, 22); panel.add(lblNotas);
        txtNotas = new JTextArea(); txtNotas.setLineWrap(true); txtNotas.setWrapStyleWord(true); txtNotas.setFont(Estilos.letra(12));
        JScrollPane scrollNotas = new JScrollPane(txtNotas); scrollNotas.setBounds(120, 305, 340, 60); panel.add(scrollNotas);

        JButton btnNuevo = new JButton("Nuevo"); btnNuevo.setBounds(45, 390, 85, 32); Estilos.aplicarBotonSecundario(btnNuevo); panel.add(btnNuevo);
        JButton btnGuardar = new JButton("Guardar"); btnGuardar.setBounds(140, 390, 95, 32); Estilos.aplicarBotonPrincipal(btnGuardar); panel.add(btnGuardar);
        JButton btnActualizar = new JButton("Actualizar"); btnActualizar.setBounds(245, 390, 105, 32); Estilos.aplicarBotonPrincipal(btnActualizar); panel.add(btnActualizar);
        JButton btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(360, 390, 90, 32); Estilos.aplicarBotonPeligro(btnEliminar); panel.add(btnEliminar);

        tablaMascotas.getSelectionModel().addListSelectionListener(e -> seleccionarMascota());
        btnNuevo.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { limpiarMascota(); } });
        btnGuardar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { guardarMascota(); } });
        btnActualizar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { actualizarMascota(); } });
        btnEliminar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { eliminarMascota(); } });
    }

    private void crearPanelSolicitudes(JPanel fondo) {
        JPanel panel = new JPanel();
        Estilos.aplicarPanel(panel);
        panel.setBounds(520, 85, 480, 465);
        fondo.add(panel);

        JLabel titulo = new JLabel("Solicitudes de adopcion", SwingConstants.CENTER);
        titulo.setFont(Estilos.letraNegrita(19));
        titulo.setBounds(0, 10, 480, 28);
        panel.add(titulo);

        tablaSolicitudes = new JTable();
        Estilos.aplicarTabla(tablaSolicitudes);
        JScrollPane scroll = new JScrollPane(tablaSolicitudes);
        scroll.setBounds(15, 45, 450, 145);
        panel.add(scroll);

        JLabel lblEspecie = new JLabel("Especie:"); lblEspecie.setBounds(20, 215, 90, 24); panel.add(lblEspecie);
        cboEspecieSolicitud = new JComboBox<ItemCombo>(); cboEspecieSolicitud.setBounds(120, 215, 250, 26); panel.add(cboEspecieSolicitud);

        JLabel lblMotivo = new JLabel("Motivo:"); lblMotivo.setBounds(20, 255, 90, 24); panel.add(lblMotivo);
        txtMotivo = new JTextArea(); txtMotivo.setLineWrap(true); txtMotivo.setWrapStyleWord(true); txtMotivo.setFont(Estilos.letra(12));
        JScrollPane scrollMotivo = new JScrollPane(txtMotivo); scrollMotivo.setBounds(120, 255, 330, 65); panel.add(scrollMotivo);

        JLabel lblExp = new JLabel("Experiencia:"); lblExp.setBounds(20, 335, 90, 24); panel.add(lblExp);
        txtExperiencia = new JTextArea(); txtExperiencia.setLineWrap(true); txtExperiencia.setWrapStyleWord(true); txtExperiencia.setFont(Estilos.letra(12));
        JScrollPane scrollExp = new JScrollPane(txtExperiencia); scrollExp.setBounds(120, 335, 330, 55); panel.add(scrollExp);

        JButton btnEnviar = new JButton("Enviar solicitud"); btnEnviar.setBounds(170, 410, 150, 32); Estilos.aplicarBotonPrincipal(btnEnviar); panel.add(btnEnviar);
        btnEnviar.addActionListener(new ActionListener() { @Override public void actionPerformed(ActionEvent e) { enviarSolicitud(); } });
    }

    private void cargarCombos() {
        try {
            especieDAO.llenarCombo(cboEspecieMascota);
            especieDAO.llenarCombo(cboEspecieSolicitud);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar especies.\n" + ex.getMessage());
        }
    }

    private void cargarTablas() {
        try {
            tablaMascotas.setModel(mascotaDAO.listarPorUsuario(usuario.getIdUsuario()));
            tablaSolicitudes.setModel(solicitudDAO.listarPorUsuario(usuario.getIdUsuario()));
            Estilos.aplicarTabla(tablaMascotas);
            Estilos.aplicarTabla(tablaSolicitudes);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar datos.\n" + ex.getMessage());
        }
    }

    private void seleccionarMascota() {
        int fila = tablaMascotas.getSelectedRow();
        if (fila < 0 || tablaMascotas.getValueAt(fila, 0) == null) return;
        txtIdMascota.setText(tablaMascotas.getValueAt(fila, 0).toString());
        txtNombreMascota.setText(tablaMascotas.getValueAt(fila, 1).toString());
        txtTipoAnimal.setText(tablaMascotas.getValueAt(fila, 2).toString());
        spEdad.setValue(Integer.parseInt(tablaMascotas.getValueAt(fila, 3).toString()));
        Object notas = tablaMascotas.getValueAt(fila, 5);
        txtNotas.setText(notas == null ? "" : notas.toString());
    }

    private Integer idEspecieSeleccionada(JComboBox<ItemCombo> combo) {
        ItemCombo item = (ItemCombo) combo.getSelectedItem();
        return item == null ? null : item.getId();
    }

    private void guardarMascota() {
        String nombre = txtNombreMascota.getText().trim();
        String tipo = txtTipoAnimal.getText().trim();
        if (nombre.isEmpty() || tipo.isEmpty()) { JOptionPane.showMessageDialog(this, "Ingrese nombre y tipo de animal."); return; }
        try {
            mascotaDAO.insertar(usuario.getIdUsuario(), idEspecieSeleccionada(cboEspecieMascota), nombre, tipo, (Integer) spEdad.getValue(), txtNotas.getText().trim());
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CREAR_MASCOTA", "Registro la mascota: " + nombre);
            limpiarMascota(); cargarTablas();
            JOptionPane.showMessageDialog(this, "Mascota guardada en MySQL.");
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al guardar.\n" + ex.getMessage()); }
    }

    private void actualizarMascota() {
        if (txtIdMascota.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione una mascota."); return; }
        String nombre = txtNombreMascota.getText().trim();
        String tipo = txtTipoAnimal.getText().trim();
        if (nombre.isEmpty() || tipo.isEmpty()) { JOptionPane.showMessageDialog(this, "Ingrese nombre y tipo."); return; }
        try {
            mascotaDAO.actualizar(Integer.parseInt(txtIdMascota.getText()), usuario.getIdUsuario(), idEspecieSeleccionada(cboEspecieMascota), nombre, tipo, (Integer) spEdad.getValue(), txtNotas.getText().trim());
            new HistorialDAO().registrar(usuario.getIdUsuario(), "ACTUALIZAR_MASCOTA", "Actualizo la mascota: " + nombre);
            limpiarMascota(); cargarTablas();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al actualizar.\n" + ex.getMessage()); }
    }

    private void eliminarMascota() {
        if (txtIdMascota.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione una mascota."); return; }
        if (JOptionPane.showConfirmDialog(this, "Eliminar mascota seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            mascotaDAO.eliminar(Integer.parseInt(txtIdMascota.getText()), usuario.getIdUsuario());
            new HistorialDAO().registrar(usuario.getIdUsuario(), "ELIMINAR_MASCOTA", "Elimino una mascota registrada.");
            limpiarMascota(); cargarTablas();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al eliminar.\n" + ex.getMessage()); }
    }

    private void enviarSolicitud() {
        String motivo = txtMotivo.getText().trim();
        String experiencia = txtExperiencia.getText().trim();
        if (cboEspecieSolicitud.getSelectedItem() == null || motivo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione especie y escriba el motivo."); return;
        }
        try {
            solicitudDAO.crear(usuario.getIdUsuario(), idEspecieSeleccionada(cboEspecieSolicitud), motivo, experiencia);
            new HistorialDAO().registrar(usuario.getIdUsuario(), "CREAR_SOLICITUD", "Creo una solicitud de adopcion.");
            txtMotivo.setText(""); txtExperiencia.setText(""); cargarTablas();
            JOptionPane.showMessageDialog(this, "Solicitud guardada en MySQL.");
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Error al enviar solicitud.\n" + ex.getMessage()); }
    }

    private void limpiarMascota() {
        txtIdMascota.setText(""); txtNombreMascota.setText(""); txtTipoAnimal.setText(""); spEdad.setValue(0); txtNotas.setText("");
        tablaMascotas.clearSelection();
    }
}
