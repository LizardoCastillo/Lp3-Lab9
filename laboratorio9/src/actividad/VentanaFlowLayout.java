package actividad;

import javax.swing.*;
import java.awt.*;

public class VentanaFlowLayout extends JFrame {

    public VentanaFlowLayout() {

        setTitle("FlowLayout");
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(173, 216, 230));

        JLabel etiqueta = new JLabel("Escribe tu nombre:");
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField campoTexto = new JTextField(12);
        campoTexto.setBackground(Color.WHITE);
        campoTexto.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton botonSaludar = new JButton("Saludar");
        botonSaludar.setBackground(new Color(144, 238, 144));
        botonSaludar.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel etiquetaRespuesta = new JLabel("");
        etiquetaRespuesta.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaRespuesta.setForeground(new Color(0, 0, 128));

        botonSaludar.addActionListener(e -> {
            etiquetaRespuesta.setText("¡Hola, " + campoTexto.getText() + "!");
        });

        add(etiqueta);
        add(campoTexto);
        add(botonSaludar);
        add(etiquetaRespuesta);

        setVisible(true);
    }

    public static void main(String[] args) {
        new VentanaFlowLayout();
    }
}
