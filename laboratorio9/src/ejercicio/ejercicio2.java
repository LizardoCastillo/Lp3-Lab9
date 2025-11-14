package ejercicio;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.event.*;

public class ejercicio2 {

	private JFrame frame;
	private JTextField txtNombre;
	private JTextField txtDni;
	private JTextField txtFecha;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ejercicio2 window = new ejercicio2();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ejercicio2() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 600, 450);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(30, 20, 120, 20);
		frame.getContentPane().add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(150, 20, 160, 22);
		frame.getContentPane().add(txtNombre);

		JLabel lblDni = new JLabel("DNI:");
		lblDni.setBounds(30, 60, 120, 20);
		frame.getContentPane().add(lblDni);

		txtDni = new JTextField();
		txtDni.setBounds(150, 60, 160, 22);
		frame.getContentPane().add(txtDni);

		JLabel lblFecha = new JLabel("Fecha viaje:");
		lblFecha.setBounds(30, 100, 120, 20);
		frame.getContentPane().add(lblFecha);

		txtFecha = new JTextField();
		txtFecha.setBounds(150, 100, 160, 22);
		frame.getContentPane().add(txtFecha);

		JCheckBox chkAudifonos = new JCheckBox("Audífonos");
		chkAudifonos.setBounds(30, 150, 130, 20);
		frame.getContentPane().add(chkAudifonos);

		JCheckBox chkManta = new JCheckBox("Manta");
		chkManta.setBounds(30, 180, 130, 20);
		frame.getContentPane().add(chkManta);

		JCheckBox chkRevistas = new JCheckBox("Revistas");
		chkRevistas.setBounds(30, 210, 130, 20);
		frame.getContentPane().add(chkRevistas);

		JLabel lblPiso = new JLabel("Piso:");
		lblPiso.setBounds(240, 150, 80, 20);
		frame.getContentPane().add(lblPiso);

		JRadioButton rdbPiso1 = new JRadioButton("1er Piso");
		rdbPiso1.setBounds(300, 150, 100, 20);
		frame.getContentPane().add(rdbPiso1);

		JRadioButton rdbPiso2 = new JRadioButton("2do Piso");
		rdbPiso2.setBounds(300, 180, 100, 20);
		frame.getContentPane().add(rdbPiso2);

		ButtonGroup grupoPisos = new ButtonGroup();
		grupoPisos.add(rdbPiso1);
		grupoPisos.add(rdbPiso2);

		JLabel lblOrigen = new JLabel("Origen:");
		lblOrigen.setBounds(262, 230, 80, 20);
		frame.getContentPane().add(lblOrigen);

		JComboBox<String> comboOrigen = new JComboBox<>();
		comboOrigen.addItem("Lima");
		comboOrigen.addItem("Arequipa");
		comboOrigen.addItem("Cusco");
		comboOrigen.addItem("Puno");
		comboOrigen.setBounds(322, 229, 140, 22);
		frame.getContentPane().add(comboOrigen);

		JLabel lblDestino = new JLabel("Destino:");
		lblDestino.setBounds(262, 270, 80, 20);
		frame.getContentPane().add(lblDestino);

		JComboBox<String> comboDestino = new JComboBox<>();
		comboDestino.addItem("Lima");
		comboDestino.addItem("Arequipa");
		comboDestino.addItem("Cusco");
		comboDestino.addItem("Puno");
		comboDestino.setBounds(322, 269, 140, 22);
		frame.getContentPane().add(comboDestino);

		JLabel lblServicio = new JLabel("Tipo de servicio:");
		lblServicio.setBounds(30, 260, 120, 20);
		frame.getContentPane().add(lblServicio);

		String[] servicios = {"Económico", "Standard", "VIP"};
		JList<String> listaServicios = new JList<>(servicios);
		listaServicios.setBounds(150, 240, 100, 60);
		frame.getContentPane().add(listaServicios);

		JButton btnMostrar = new JButton("Mostrar resumen");
		btnMostrar.setBounds(100, 330, 160, 30);
		frame.getContentPane().add(btnMostrar);

		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(300, 330, 120, 30);
		frame.getContentPane().add(btnLimpiar);

		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String nombre = txtNombre.getText();
				String dni = txtDni.getText();
				String fecha = txtFecha.getText();

				String piso = rdbPiso1.isSelected() ? "1er Piso" :
						      rdbPiso2.isSelected() ? "2do Piso" : "No seleccionado";

				String origen = comboOrigen.getSelectedItem().toString();
				String destino = comboDestino.getSelectedItem().toString();
				String servicio = listaServicios.getSelectedValue();

				String opcionales = "";
				if (chkAudifonos.isSelected()) opcionales += "Audífonos ";
				if (chkManta.isSelected()) opcionales += "Manta ";
				if (chkRevistas.isSelected()) opcionales += "Revistas ";

				JOptionPane.showMessageDialog(frame,
					"--- Resumen del Pasajero ---\n" +
					"Nombre: " + nombre + "\n" +
					"DNI: " + dni + "\n" +
					"Fecha: " + fecha + "\n" +
					"Piso: " + piso + "\n" +
					"Origen: " + origen + "\n" +
					"Destino: " + destino + "\n" +
					"Servicio: " + servicio + "\n" +
					"Opcionales: " + (opcionales.equals("") ? "Ninguno" : opcionales)
				);
			}
		});

		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtNombre.setText("");
				txtDni.setText("");
				txtFecha.setText("");
				chkAudifonos.setSelected(false);
				chkManta.setSelected(false);
				chkRevistas.setSelected(false);
				grupoPisos.clearSelection();
				comboOrigen.setSelectedIndex(0);
				comboDestino.setSelectedIndex(0);
				listaServicios.clearSelection();
			}
		});
	}
}

