
package main;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class seguimientoInfo extends JFrame{
   
    public seguimientoInfo() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Seguimiento de Adopción");
        setSize(780, 470);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(new Color(248, 243, 240));


        JButton btnInicio = new JButton();

        try {
            btnInicio.setIcon(new ImageIcon(
                    getClass().getResource("/img/casa.png")));
        } catch (Exception e) {
            btnInicio.setText("Inicio");
        }

        btnInicio.setBounds(10, 10, 50, 50);
        btnInicio.setBorderPainted(false);
        btnInicio.setContentAreaFilled(false);

        fondo.add(btnInicio);

        JLabel logo = new JLabel();

        try {
            logo.setIcon(new ImageIcon(
                    getClass().getResource("/img/logo.png")));
        } catch (Exception e) {
            logo.setText("LOGO");
        }

        logo.setBounds(250, 10, 260, 70);
        fondo.add(logo);

      
        JLabel titulo = new JLabel("Seguimiento de adopción");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(231, 140, 140));
        titulo.setBounds(250, 85, 320, 35);

        fondo.add(titulo);


        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(null);
        tarjeta.setBounds(130, 135, 460, 105);
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(new LineBorder(
                new Color(220, 220, 220), 1, true));


        JLabel foto = new JLabel();

        try {
            foto.setIcon(new ImageIcon(
                    getClass().getResource("/img/perro.png")));
        } catch (Exception e) {
            foto.setText("Perro");
        }

        foto.setBounds(15, 15, 90, 75);

        tarjeta.add(foto);


        JLabel nombre = new JLabel("Nombre : Luna");
        nombre.setBounds(120, 15, 200, 20);

        JLabel raza = new JLabel("Raza : Perro");
        raza.setBounds(120, 35, 200, 20);

        JLabel edad = new JLabel("Edad : 3 años");
        edad.setBounds(120, 55, 200, 20);

        JLabel certificado = new JLabel("Certificado:");
        certificado.setBounds(120, 75, 100, 20);

        JButton btnPDF = new JButton("PDF");
        btnPDF.setBounds(190, 73, 60, 22);

        tarjeta.add(nombre);
        tarjeta.add(raza);
        tarjeta.add(edad);
        tarjeta.add(certificado);
        tarjeta.add(btnPDF);

        // Estado

        JLabel estadoTxt = new JLabel("Estado actual");
        estadoTxt.setBounds(340, 10, 100, 20);

        JButton estado = new JButton("En revisión");
        estado.setBounds(330, 35, 90, 28);
        estado.setBackground(new Color(240,120,120));
        estado.setForeground(Color.WHITE);

        JLabel fecha = new JLabel("Fecha de solicitud:");
        fecha.setBounds(340, 65, 120, 20);

        JLabel fechaValor = new JLabel("22/05/2024");
        fechaValor.setBounds(355, 83, 100, 20);

        tarjeta.add(estadoTxt);
        tarjeta.add(estado);
        tarjeta.add(fecha);
        tarjeta.add(fechaValor);

        fondo.add(tarjeta);

      
        JPanel historial = new JPanel();
        historial.setLayout(null);
        historial.setBackground(new Color(250,246,242));
        historial.setBounds(145, 255, 350, 120);

        JLabel lblHistorial =
                new JLabel("Historial");

        lblHistorial.setFont(
                new Font("Arial", Font.BOLD, 24));

        lblHistorial.setBounds(15, 0, 150, 30);

        historial.add(lblHistorial);

        JLabel paso1 =
                new JLabel("● Solicitud enviada");

        paso1.setForeground(
                new Color(240,100,100));

        paso1.setBounds(15, 35, 180, 20);

        historial.add(paso1);

        JLabel fecha1 =
                new JLabel("(22/05/2024)");

        fecha1.setBounds(220, 35, 100, 20);

        historial.add(fecha1);

        JLabel paso2 =
                new JLabel("● Revisión de requisitos");

        paso2.setForeground(
                new Color(240,100,100));

        paso2.setBounds(15, 58, 180, 20);

        historial.add(paso2);

        JLabel fecha2 =
                new JLabel("(23/05/2024)");

        fecha2.setBounds(220, 58, 100, 20);

        historial.add(fecha2);

        JLabel paso3 =
                new JLabel("● Entrevista programada");

        paso3.setForeground(Color.GRAY);

        paso3.setBounds(15, 81, 180, 20);

        historial.add(paso3);

        JLabel fecha3 =
                new JLabel("(Pendiente)");

        fecha3.setBounds(220, 81, 100, 20);

        historial.add(fecha3);

        JLabel paso4 =
                new JLabel("● Decisión final");

        paso4.setForeground(Color.GRAY);

        paso4.setBounds(15, 104, 180, 20);

        historial.add(paso4);

        JLabel fecha4 =
                new JLabel("(Pendiente)");

        fecha4.setBounds(220, 104, 100, 20);

        historial.add(fecha4);

        fondo.add(historial);

        
        JButton btnRequisitos =
                new JButton(
                        "Revisar requisitos para la adopción");

        btnRequisitos.setBounds(
                240,
                390,
                260,
                25);

        fondo.add(btnRequisitos);

        add(fondo);
    }
}

