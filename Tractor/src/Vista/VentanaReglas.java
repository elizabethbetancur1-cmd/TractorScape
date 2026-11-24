package Vista;

import javax.swing.*;
import java.awt.*;

// VISTA: ventana con las reglas del juego (solo construye la interfaz).
// Los eventos de los botones los maneja ControladorReglas.
public class VentanaReglas extends JFrame {

    private JButton botonVolver;
    private JButton botonJugar;

    public VentanaReglas() {

        setTitle("Reglas del Juego");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("REGLAS DEL JUEGO");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel regla1 = new JLabel("1. El jugador comienza con 3 vidas.");
        regla1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel regla2 = new JLabel("2. Si es impactado por una vaca pierde una vida.");
        regla2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel regla3 = new JLabel("3. El juego consta de 4 niveles de 10 puntos cada uno.");
        regla3.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel regla4 = new JLabel("4. Cuando el número de vidas llegue a 0, el jugador pierde la partida");
        regla4.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel regla5 = new JLabel("5. Cada 10 puntos superados aumenta la velocidad de movimiento de los enemigos.");
        regla5.setAlignmentX(Component.CENTER_ALIGNMENT);

        botonVolver = new JButton("VOLVER");
        botonVolver.setAlignmentX(Component.CENTER_ALIGNMENT);

        botonJugar = new JButton("JUGAR");
        botonJugar.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));
        panel.add(regla1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regla2);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regla3);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regla4);
        panel.add(Box.createVerticalStrut(10));
        panel.add(regla5);
        panel.add(Box.createVerticalStrut(30));
        panel.add(botonJugar);
        panel.add(Box.createVerticalStrut(15));
        panel.add(botonVolver);


        add(panel);
    }

    public AbstractButton getBotonVolver() {
        return botonVolver;
    }

    public AbstractButton getBotonJugar() {

        return botonJugar;
    }
}