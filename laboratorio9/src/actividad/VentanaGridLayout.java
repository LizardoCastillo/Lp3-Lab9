package actividad;

import javax.swing.*;
import java.awt.*;

public class VentanaGridLayout extends JFrame {
    public VentanaGridLayout() {

        setTitle("GridLayout");
        setLayout(new GridLayout(3, 2, 10, 10));
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(173, 216, 230));

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField txtUsuario = new JTextField();
        txtUsuario.setBackground(Color.WHITE);
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBackground(Color.WHITE);
        txtPass.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBackground(new Color(144, 238, 144));
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel lblResultado = new JLabel("");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        lblResultado.setForeground(new Color(0, 0, 128));

        btnLogin.addActionListener(e -> {
            String usuario = txtUsuario.getText();
            String pass = new String(txtPass.getPassword());
            if (usuario.equals("admin") && pass.equals("1234")) {
                lblResultado.setText("Acceso concedido :)");
            } else {
                lblResultado.setText("Acceso denegado :(");
            }
        });

        add(lblUsuario);
        add(txtUsuario);
        add(lblPass);
        add(txtPass);
        add(btnLogin);
        add(lblResultado);

        setVisible(true);
    }

    public static void main(String[] args) {
        new VentanaGridLayout();
    }
}
