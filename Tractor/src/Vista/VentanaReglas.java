package Vista;

import javax.swing.*;
import java.awt.*;

// VISTA: ventana con las reglas del juego (solo construye la interfaz).
// Los eventos de los botones los maneja ControladorReglas.
/**
 * Presenta las reglas del juego y los botones para navegar.
 */

public class VentanaReglas extends JFrame {

    /** Botón para regresar a la portada. */
    private JButton volver;
    /** Botón para iniciar una partida desde las reglas. */
    private JButton jugar;

    /**
     * Crea una instancia de VentanaReglas.
     */

    public VentanaReglas() {

        setTitle("Reglas del Juego");
        setSize(850, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon fondoOriginal = new ImageIcon(
                getClass().getResource("/Resource/FondoReglas.png")
        );
        Image fondoEscalado = fondoOriginal.getImage().getScaledInstance(850, 700, Image.SCALE_SMOOTH);
        JLabel fondo = new JLabel(new ImageIcon(fondoEscalado));
        fondo.setLayout(new GridBagLayout());
        setContentPane(fondo);

        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setPreferredSize(new Dimension(760, 610));
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 26, 18, 26));
        contenido.setBackground(new Color(255, 255, 255, 225));

        JLabel titulo = new JLabel("REGLAS DEL JUEGO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(35, 70, 35));
        contenido.add(titulo, BorderLayout.NORTH);

        JPanel listaReglas = new JPanel();
        listaReglas.setLayout(new BoxLayout(listaReglas, BoxLayout.Y_AXIS));
        listaReglas.setOpaque(false);

        String[] reglas = {
                "1. Comienzas con 3 vidas y puedes tener hasta un máximo de 5.",
                "2. Presiona la barra espaciadora para hacer saltar el tractor y esquivar las vacas o en su defecto el joystick",
                "3. Cada vaca normal que esquivas suma 1 punto.",
                "4. Si una vaca normal toca el tractor, pierdes 1 vida. La partida termina al quedarte sin vidas.",
                "5. Al llegar a 10, 20, 30 o 40 puntos, subes de nivel y comienza una invencibilidad de 10 segundos.",
                "6. Durante la invencibilidad aparece un corazón que avanza hacia el tractor. Tócalo para ganar 1 vida; si ya tienes 5, no recibes otra.",
                "7. El corazón desaparece al tocarlo o si sale de la pantalla. No aparecen vacas durante la invencibilidad.",
                "8. Cuando termina la invencibilidad, la vaca normal reaparece desde la derecha.",
                "9. Al terminar la partida se muestra tu puntaje, tiempo y el top 3. Puedes volver a la portada o jugar de nuevo."
        };

        for (String regla : reglas) {
            JLabel texto = new JLabel("<html><div style='width:690px'>" + regla + "</div></html>");
            texto.setFont(new Font("Arial", Font.PLAIN, 17));
            texto.setForeground(new Color(30, 45, 30));
            texto.setAlignmentX(Component.LEFT_ALIGNMENT);
            listaReglas.add(texto);
            listaReglas.add(Box.createVerticalStrut(12));
        }

        JScrollPane desplazamiento = new JScrollPane(listaReglas);
        desplazamiento.setBorder(null);
        desplazamiento.setOpaque(false);
        desplazamiento.getViewport().setOpaque(false);
        contenido.add(desplazamiento, BorderLayout.CENTER);

        volver = new JButton("VOLVER");
        jugar = new JButton("JUGAR");
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        botones.setOpaque(false);
        botones.add(volver);
        botones.add(jugar);
        contenido.add(botones, BorderLayout.SOUTH);

        fondo.add(contenido);
    }

    /**
     * Devuelve el valor de BtnVolver.
     * @return resultado de la operación
     */

    public JButton getBtnVolver() {
        return volver;
    }

    /**
     * Devuelve el valor de BtnJugar.
     * @return resultado de la operación
     */

    public JButton getBtnJugar() {
        return jugar;
    }
}