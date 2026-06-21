import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Eliminar extends javax.swing.JFrame {

    private JTextField txtBusqueda;
    private JButton btnEliminar;
    private JButton btnCerrar;

    public Eliminar() {
        crearVentanaEliminar();
    }

    private void crearVentanaEliminar() {
        setTitle("Eliminar mascota");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 260);
        setMinimumSize(new Dimension(520, 260));
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color(248, 239, 234));
        setContentPane(fondo);

        JLabel titulo = new JLabel("ELIMINAR REGISTRO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 0, 10, 0));
        fondo.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(new Color(248, 239, 234));
        fondo.add(centro, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblBusqueda = new JLabel("ID o nombre del animal:");
        lblBusqueda.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        centro.add(lblBusqueda, gbc);

        txtBusqueda = new JTextField();
        txtBusqueda.setPreferredSize(new Dimension(260, 28));
        txtBusqueda.setBackground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;
        centro.add(txtBusqueda, gbc);

        btnEliminar = new JButton("ELIMINAR");
        btnEliminar.setBackground(new Color(234, 142, 138));
        btnEliminar.setFocusPainted(false);
        btnEliminar.addActionListener(e -> eliminarRegistro());

        btnCerrar = new JButton("CERRAR");
        btnCerrar.setBackground(new Color(248, 239, 234));
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dispose());

        JPanel botones = new JPanel();
        botones.setBackground(new Color(248, 239, 234));
        botones.add(btnEliminar);
        botones.add(btnCerrar);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0;
        centro.add(botones, gbc);

        JLabel ayuda = new JLabel("Puedes escribir el ID completo o parte del nombre, por ejemplo: Husky", SwingConstants.CENTER);
        ayuda.setFont(new Font("Arial", Font.PLAIN, 12));
        ayuda.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 20, 0));
        fondo.add(ayuda, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(btnEliminar);
    }

    private void eliminarRegistro() {
        String busqueda = txtBusqueda.getText().trim();

        if (busqueda.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el ID o el nombre del animal que deseas eliminar.");
            txtBusqueda.requestFocus();
            return;
        }

        try {
            MascotaInfo mascota = MascotaInfoDAO.buscar(busqueda);

            if (mascota == null) {
                JOptionPane.showMessageDialog(this, "No se encontró ningún registro con: " + busqueda);
                txtBusqueda.requestFocus();
                return;
            }

            int confirmar = JOptionPane.showConfirmDialog(
                    this,
                    "Se eliminará este registro:\n\n"
                    + "ID: " + mascota.getIdInfo() + "\n"
                    + "Animal: " + mascota.getNombreAnimal() + "\n\n"
                    + "¿Deseas continuar?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            boolean eliminado = MascotaInfoDAO.eliminarPorId(mascota.getIdInfo());

            if (eliminado) {
                JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.");
                txtBusqueda.setText("");
                actualizarVentanaPrincipal();
                txtBusqueda.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el registro. Intenta nuevamente.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void actualizarVentanaPrincipal() {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if (window instanceof MascotasINFOCONTEN) {
                MascotasINFOCONTEN principal = (MascotasINFOCONTEN) window;
                principal.mostrarInfo("INFORMACIÓN", "Registro eliminado. Haz una nueva búsqueda.", "", "");
                break;
            }
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Eliminar().setVisible(true));
    }
}
