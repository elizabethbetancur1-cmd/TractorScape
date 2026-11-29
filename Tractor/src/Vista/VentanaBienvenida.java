package Vista;

import javax.swing.*;
import java.awt.*;

// VISTA: ventana de bienvenida del juego (solo construye la interfaz).
// Los eventos de los botones los maneja ControladorBienvenida.
/**
 * Construye la portada del videojuego y expone sus botones de navegación.
 */

public class VentanaBienvenida extends JFrame {

    /** Botón que comienza una partida. */
    private JButton iniciar;
    /** Botón que abre la ventana con las reglas. */
    private JButton instrucciones;
    /** Botón que muestra el ranking de jugadores. */
    private JButton topJugadores;

    /**
     * Crea una instancia de VentanaBienvenida.
     */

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

        ImageIcon fondo = new ImageIcon(getClass().getResource("/Resource/FondoBienvenida.jpeg"));
        JLabel imagenFondo = new JLabel(fondo);
        setContentPane(imagenFondo);

        imagenFondo.setLayout(new BorderLayout());
        imagenFondo.add(panel);

        // Logo
        ImageIcon logo = new ImageIcon(getClass().getResource("/Resource/LogoUAM.png"));
        Image imagenEscalada = logo.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        JLabel imagen = new JLabel(new ImageIcon(imagenEscalada));
        imagen.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Nombre materia
        JLabel materia = new JLabel("Programacion orientada a objetos");
        materia.setFont(new Font("Arial", Font.BOLD, 20));
        materia.setForeground(new Color(25, 45, 35));
        materia.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Integrantes
        JLabel integrantes1 = new JLabel("Elizabeth Betancur");
        integrantes1.setFont(new Font("Arial", Font.BOLD, 18));
        integrantes1.setForeground(new Color(25, 45, 35));
        integrantes1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel integrantes2 = new JLabel("Maria Jose Parra");
        integrantes2.setFont(new Font("Arial", Font.BOLD, 18));
        integrantes2.setForeground(new Color(25, 45, 35));
        integrantes2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel integrantes3 = new JLabel("Alejandro Castaño");
        integrantes3.setFont(new Font("Arial", Font.BOLD, 18));
        integrantes3.setForeground(new Color(25, 45, 35));
        integrantes3.setAlignmentX(Component.CENTER_ALIGNMENT);

        iniciar = new JButton("INICIAR");
        iniciar.setAlignmentX(Component.CENTER_ALIGNMENT);

        instrucciones = new JButton("INSTRUCCIONES");
        instrucciones.setAlignmentX(Component.CENTER_ALIGNMENT);
        topJugadores = new JButton("TOP JUGADORES");
        topJugadores.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(20));
        panel.add(imagen);
        panel.add(Box.createVerticalStrut(20));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(10));
        panel.add(materia);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrantes1);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrantes2);
        panel.add(Box.createVerticalStrut(10));
        panel.add(integrantes3);
        panel.add(Box.createVerticalStrut(20));
        panel.add(iniciar);
        panel.add(instrucciones);
        panel.add(topJugadores);
    }

    /**
     * Devuelve el valor de BtnIniciar.
     * @return resultado de la operación
     */

    public JButton getBtnIniciar() {
        return iniciar;
    }

    /**
     * Devuelve el valor de BtnInstrucciones.
     * @return resultado de la operación
     */

    public JButton getBtnInstrucciones() {
        return instrucciones;
    }

    /**
     * Devuelve el valor de BtnTopJugadores.
     * @return resultado de la operación
     */

    public JButton getBtnTopJugadores() {
        return topJugadores;
    }
}
