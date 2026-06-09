
package main;


import javax.swing.*;
import java.awt.*;

public class BienvenidaAdmin extends JFrame {
public JButton btnUsuarios, btnMascotas, btnInformacion;


public BienvenidaAdmin() {
setTitle("TIER Panel de Administración");
setSize(850, 540);
setLocationRelativeTo(null);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLayout(null);

getContentPane().setBackground (EstiloAdmin.FONDO_CREMA);

JLabel lblEsquina1 = new JLabel();
lblEsquina1.setBounds(0, 0, 240, 220);
cargarImagen (lblEsquina1, "src/Imagenes/Esquina1_Tier.png", 240, 220);
add(lblEsquina1);
JLabel lblEsquina2 = new JLabel();
lblEsquina2.setBounds (580, 320, 270, 220);
cargarImagen (lblEsquina2, "src/Imagenes/Esquina2_Tier.png", 270, 220);
add(lblEsquina2);

JLabel lblLogo = new JLabel();
lblLogo.setBounds (510, 20, 220, 60);
cargarImagen (lblLogo, "src/Imagenes/Logo_Tier.png", 220, 60);
add(lblLogo);

JLabel lblAvatar = new JLabel();
lblAvatar.setBounds(750, 22, 55, 55);
cargarImagen (lblAvatar, "src/Imagenes/Usuario_Tier.png", 55, 55);
add(lblAvatar);

JLabel lblBienvenido = new JLabel("Bienvenido de vuelta", SwingConstants.CENTER);
lblBienvenido.setBounds (150, 160, 550, 50);
lblBienvenido.setFont(EstiloAdmin.FUENTE_BIENVENIDO);
lblBienvenido.setForeground (Color.BLACK);
add(lblBienvenido);

JLabel lblAdmin = new JLabel("Administrador", SwingConstants.CENTER);
lblAdmin.setBounds (150, 215, 550, 40);
lblAdmin.setFont (EstiloAdmin.FUENTE_ADMINISTRADOR);
lblAdmin.setForeground (EstiloAdmin.COLOR_ADMIN);
add(lblAdmin);

btnUsuarios = new JButton("Usuarios");
btnUsuarios.setBounds (150, 300, 240, 45);
btnUsuarios.setBackground (EstiloAdmin.BOTON_USUARIOS);
btnUsuarios.setFont(EstiloAdmin.FUENTE_BOTONES);
btnUsuarios.setForeground (EstiloAdmin.TEXTO_MENU);
btnUsuarios.setFocusPainted(false);
btnUsuarios.setBorder(BorderFactory.createLineBorder(EstiloAdmin.BOTON_USUARIOS, 10, true));
 
add(btnUsuarios);

btnMascotas = new JButton("Mascotas");
btnMascotas.setBounds(460, 300, 240, 45);
btnMascotas.setBackground (EstiloAdmin.BOTON_MASCOTAS);
btnMascotas.setFont(EstiloAdmin.FUENTE_BOTONES);
btnMascotas.setForeground (EstiloAdmin.TEXTO_MENU);
btnMascotas.setFocusPainted(false);
btnMascotas.setBorder(BorderFactory.createLineBorder(EstiloAdmin.BOTON_MASCOTAS, 10, true));
add(btnMascotas);

btnInformacion = new JButton("Información");
btnInformacion.setBounds (305, 385, 240, 45);
btnInformacion.setBackground (EstiloAdmin.BOTON_INFO);
btnInformacion.setFont(EstiloAdmin.FUENTE_BOTONES);
btnInformacion.setForeground (EstiloAdmin.TEXTO_MENU);
btnInformacion.setFocusPainted (false);
btnInformacion.setBorder(BorderFactory.createLineBorder(EstiloAdmin.BOTON_INFO, 10, true));
add(btnInformacion);
}
// Cargador e igualador de imágenes directo desde disco
private void cargarImagen (JLabel label, String ruta, int w, int h) {
try {
ImageIcon iconoOriginal = new ImageIcon(ruta);
if (iconoOriginal.getImageLoadStatus() == java.awt.MediaTracker.COMPLETE) {
Image img = iconoOriginal.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
label.setIcon(new ImageIcon(img));
} else {
System.out.println("No se encontró la imagen en:" + ruta);
}
} catch (Exception e) {
System.out.println("Error gráfico:" + e.getMessage());
}
}
}