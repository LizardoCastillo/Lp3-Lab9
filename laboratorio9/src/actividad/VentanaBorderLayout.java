package actividad;

import javax.swing.*;
import java.awt.*;

public class VentanaBorderLayout extends JFrame {
    public VentanaBorderLayout() {

        setTitle("BorderLayout");
        setLayout(new BorderLayout());
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(173, 216, 230));

        Color verdeClaro = new Color(144, 238, 144);

        JButton btnNorte = new JButton("arriba");
        btnNorte.setBackground(verdeClaro);

        JButton btnSur = new JButton("abajo");
        btnSur.setBackground(verdeClaro);

        JButton btnEste = new JButton("derecha");
        btnEste.setBackground(verdeClaro);

        JButton btnOeste = new JButton("izquierda");
        btnOeste.setBackground(verdeClaro);

        JTextArea areaCentro = new JTextArea("CENTRO :)");
        areaCentro.setBackground(new Color(200, 230, 255));
        areaCentro.setFont(new Font("Arial", Font.PLAIN, 14));

        btnNorte.addActionListener(e -> areaCentro.setText("Presionaste el botón de ARRIBA"));
        btnSur.addActionListener(e -> areaCentro.setText("Presionaste el botón de ABAJO"));
        btnEste.addActionListener(e -> areaCentro.setText("Presionaste el botón de la DERECHA"));
        btnOeste.addActionListener(e -> areaCentro.setText("Presionaste el botón de la IZQUIERDA"));

        add(btnNorte, BorderLayout.NORTH);
        add(btnSur, BorderLayout.SOUTH);
        add(btnEste, BorderLayout.EAST);
        add(btnOeste, BorderLayout.WEST);
        add(new JScrollPane(areaCentro), BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new VentanaBorderLayout();
    }
}
