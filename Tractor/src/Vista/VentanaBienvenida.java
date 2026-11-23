package Vista;

import javax.swing.*;
import java.awt.*;

// VISTA: ventana de bienvenida del juego (solo construye la interfaz).
// Los eventos de los botones los maneja ControladorBienvenida.
public class VentanaBienvenida extends JFrame {

    private JButton botonIniciar;
    private JButton botonInstrucciones;
    private JButton botonTopJugadores;

    public VentanaBienvenida() {

        setTitle("Bienvenida");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //nombre juego
        JLabel titulo = new JLabel("TRACTOR ESCAPE ");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //para agregar fondo
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        ImageIcon iconoFondo = new ImageIcon(getClass().getResource("/Multimedia/FondoBienvenida.jpeg"));
        JLabel etiquetaFondo = new JLabel(iconoFondo);
        setContentPane(etiquetaFondo);

        etiquetaFondo.setLayout(new BorderLayout());
        etiquetaFondo.add(panel);

        // Logo
        ImageIcon logo = new ImageIcon(getClass().getResource("/Multimedia/LogoUAM.png"));
        Image imagenEscalada = logo.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        JLabel etiquetaLogo = new JLabel(new ImageIcon(imagenEscalada));
        etiquetaLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Nombre materia
        JLabel materia = new JLabel("Programación orientada a objetos");
        materia.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Integrantes
        JLabel integrante1 = new JLabel("Elizabeth Betancur");
        integrante1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel integrante2 = new JLabel("Maria Jose Parra");
        integrante2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel integrante3 = new JLabel("Alejandro Castaño");
        integrante3.setAlignmentX(Component.CENTER_ALIGNMENT);

        botonIniciar = new JButton("INICIAR");
        botonIniciar.setAlignmentX(Component.CENTER_ALIGNMENT);

        botonInstrucciones = new JButton("INSTRUCCIONES");
        botonInstrucciones.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonTopJugadores = new JButton("TOP JUGADORES");
        botonTopJugadores.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(etiquetaLogo);
        panel.add(Box.createVerticalStrut(20));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(10));
        panel.add(materia);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrante1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrante2);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrante3);
        panel.add(Box.createVerticalStrut(20));
        panel.add(botonIniciar);
        panel.add(botonInstrucciones);
        panel.add(botonTopJugadores);
    }

    public JButton getBotonIniciar() {
        return botonIniciar;
    }

    public JButton getBotonInstrucciones() {
        return botonInstrucciones;
    }

    public JButton getBotonTopJugadores() {
        return botonTopJugadores;
    }
}