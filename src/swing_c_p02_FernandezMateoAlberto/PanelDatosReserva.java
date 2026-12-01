package swing_c_p02_FernandezMateoAlberto;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class PanelDatosReserva extends JPanel implements ActionListener, ChangeListener, ItemListener {

	private JSpinner spinnerEntrada, spinnerSalida, spinnerHabitaciones, spinnerEdad;
	private JTextField textoNoches, textoExtra, textoImporte;
	private JComboBox<String> comboHabitacion;
	private JCheckBox checkNinos;
	private JPanel panelNinos;
	private JLabel etiquetaEdad, etiquetaExtra, etiquetaPrioridad;
	private JSlider sliderPrioridad;

	private JPanel[] panelesHabitacion = new JPanel[3];
	private JButton botonAnterior, botonSiguiente;
	private Border bordeActivo = BorderFactory.createLineBorder(Color.BLUE, 2);
	private Border bordeInactivo = BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1);

	public PanelDatosReserva() {
		this.setLayout(new GridBagLayout());
		this.setBorder(new TitledBorder("Datos de la Reserva"));

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(4, 6, 4, 6);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		JLabel etiquetaEntrada = new JLabel("Fecha entrada:");
		etiquetaEntrada.setDisplayedMnemonic('E');
		spinnerEntrada = crearSpinnerFecha(new Date());
		spinnerEntrada.addChangeListener(this);
		etiquetaEntrada.setLabelFor(spinnerEntrada);

		JLabel etiquetaSalida = new JLabel("Fecha salida:");
		etiquetaSalida.setDisplayedMnemonic('S');
		spinnerSalida = crearSpinnerFecha(sumarDia(new Date()));
		spinnerSalida.addChangeListener(this);
		etiquetaSalida.setLabelFor(spinnerSalida);

		JLabel etiquetaNoches = new JLabel("Noches:");
		textoNoches = new JTextField("1", 10);
		textoNoches.setEditable(false);

		checkNinos = new JCheckBox("¿Niños?");
		checkNinos.setMnemonic('I');
		checkNinos.addItemListener(this);

		gbc.gridy = 0;
		gbc.gridx = 0; gbc.weightx = 0.0; this.add(etiquetaEntrada, gbc);
		gbc.gridx = 1; gbc.weightx = 0.35; this.add(spinnerEntrada, gbc);
		gbc.gridx = 2; gbc.weightx = 0.0; this.add(etiquetaSalida, gbc);
		gbc.gridx = 3; gbc.weightx = 0.35; this.add(spinnerSalida, gbc);
		gbc.gridx = 4; gbc.weightx = 0.0; this.add(etiquetaNoches, gbc);
		gbc.gridx = 5; gbc.weightx = 0.30; this.add(textoNoches, gbc);
		gbc.gridx = 6; gbc.weightx = 0.0; this.add(checkNinos, gbc);

		JLabel etiquetaTipo = new JLabel("Tipo habitación:");
		etiquetaTipo.setDisplayedMnemonic('H');
		comboHabitacion = new JComboBox<>(new String[]{"Simple", "Doble", "Suite"});
		comboHabitacion.addActionListener(this);
		etiquetaTipo.setLabelFor(comboHabitacion);

		JLabel etiquetaNumHab = new JLabel("N.º habitaciones:");
		etiquetaNumHab.setDisplayedMnemonic('M');
		spinnerHabitaciones = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		spinnerHabitaciones.addChangeListener(this);
		etiquetaNumHab.setLabelFor(spinnerHabitaciones);

		gbc.gridy = 1;
		gbc.gridx = 0; gbc.weightx = 0.0; this.add(etiquetaTipo, gbc);
		gbc.gridx = 1; gbc.weightx = 0.35; this.add(comboHabitacion, gbc);
		gbc.gridx = 2; gbc.weightx = 0.0; this.add(etiquetaNumHab, gbc);
		gbc.gridx = 3; gbc.gridwidth = 3; gbc.weightx = 0.65; this.add(spinnerHabitaciones, gbc);
		gbc.gridwidth = 1;

		JPanel panelIzquierdo = new JPanel(new GridBagLayout());
		GridBagConstraints gIzq = new GridBagConstraints();
		gIzq.insets = new Insets(4, 4, 4, 4);
		gIzq.fill = GridBagConstraints.HORIZONTAL;

		panelNinos = new JPanel(new GridBagLayout());
		panelNinos.setBorder(new TitledBorder("Extras Niños"));
		GridBagConstraints gNino = new GridBagConstraints();
		gNino.insets = new Insets(2, 4, 2, 4);
		gNino.fill = GridBagConstraints.HORIZONTAL;

		etiquetaEdad = new JLabel("Edad:");
		spinnerEdad = new JSpinner(new SpinnerNumberModel(0, 0, 14, 1));
		spinnerEdad.addChangeListener(this);

		etiquetaExtra = new JLabel("Extra:");
		textoExtra = new JTextField(14);
		textoExtra.setEditable(false);

		gNino.gridx = 0; gNino.gridy = 0; gNino.weightx = 0.0; panelNinos.add(etiquetaEdad, gNino);
		gNino.gridx = 1; gNino.gridy = 0; gNino.weightx = 0.2; panelNinos.add(spinnerEdad, gNino);
		gNino.gridx = 2; gNino.gridy = 0; gNino.weightx = 0.0; panelNinos.add(etiquetaExtra, gNino);
		gNino.gridx = 3; gNino.gridy = 0; gNino.weightx = 0.8; panelNinos.add(textoExtra, gNino);
		activarNinos(false);

		gIzq.gridx = 0; gIzq.gridy = 0; gIzq.gridwidth = 2; gIzq.weightx = 1.0; gIzq.weighty = 0.0;
		panelIzquierdo.add(panelNinos, gIzq);

		gIzq.gridx = 0; gIzq.gridy = 1; gIzq.gridwidth = 2; gIzq.weighty = 0.5;
		panelIzquierdo.add(new JLabel(""), gIzq);

		JLabel etiquetaImporte = new JLabel("Importe reserva:");
		textoImporte = new JTextField("50 €");
		textoImporte.setEditable(false);

		gIzq.gridx = 0; gIzq.gridy = 2; gIzq.gridwidth = 1; gIzq.weightx = 0.0; gIzq.weighty = 0.0;
		panelIzquierdo.add(etiquetaImporte, gIzq);
		gIzq.gridx = 1; gIzq.gridy = 2; gIzq.gridwidth = 1; gIzq.weightx = 1.0;
		panelIzquierdo.add(textoImporte, gIzq);

		gIzq.gridx = 0; gIzq.gridy = 3; gIzq.gridwidth = 2; gIzq.weighty = 0.5;
		panelIzquierdo.add(new JLabel(""), gIzq);

		JPanel panelPrioridad = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
		etiquetaPrioridad = new JLabel("Prioridad: 5");
		sliderPrioridad = new JSlider(1, 10, 5);
		sliderPrioridad.setMajorTickSpacing(1);
		sliderPrioridad.setPaintTicks(true);
		sliderPrioridad.setPaintLabels(true);
		sliderPrioridad.setPreferredSize(new Dimension(210, 42));
		sliderPrioridad.addChangeListener(this);
		panelPrioridad.add(etiquetaPrioridad);
		panelPrioridad.add(sliderPrioridad);

		gIzq.gridx = 0; gIzq.gridy = 4; gIzq.gridwidth = 2; gIzq.weighty = 0.0;
		panelIzquierdo.add(panelPrioridad, gIzq);

		JPanel panelImagenes = crearPanelImagenes();

		gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
		gbc.weightx = 0.45; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
		this.add(panelIzquierdo, gbc);

		gbc.gridx = 4; gbc.gridy = 2; gbc.gridwidth = 3;
		gbc.weightx = 0.55; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
		this.add(panelImagenes, gbc);

		marcarHabitacion(0);
		calcular();
	}

	private JPanel crearPanelImagenes() {
		JPanel panel = new JPanel(new BorderLayout(5, 5));
		panel.setBorder(new TitledBorder("Imágenes de las habitaciones"));

		JPanel rejilla = new JPanel(new GridLayout(1, 3, 8, 0));
		String[] tipos = {"Simple", "Doble", "Suite"};
		String[] rutas = {"/recursos/simple.jpg", "/recursos/doble.png", "/recursos/suite.png"};

		for (int i = 0; i < 3; i++) {
			JPanel tarjeta = new JPanel(new GridBagLayout());
			tarjeta.setBackground(Color.WHITE);
			tarjeta.setBorder(bordeInactivo);

			JLabel etiqueta = new JLabel(tipos[i], JLabel.CENTER);
			etiqueta.setVerticalTextPosition(JLabel.BOTTOM);
			etiqueta.setHorizontalTextPosition(JLabel.CENTER);

			URL urlImg = getClass().getResource(rutas[i]);
			if (urlImg != null) {
				ImageIcon iconoOriginal = new ImageIcon(urlImg);
				Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(130, 95, Image.SCALE_SMOOTH);
				etiqueta.setIcon(new ImageIcon(imagenEscalada));
			} else {
				System.out.println("No se encuentra la imagen: " + rutas[i]);
			}

			tarjeta.add(etiqueta);
			panelesHabitacion[i] = tarjeta;
			rejilla.add(tarjeta);
		}

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
		botonAnterior = new JButton("Anterior");
		botonSiguiente = new JButton("Siguiente");
		botonAnterior.addActionListener(this);
		botonSiguiente.addActionListener(this);
		panelBotones.add(botonAnterior);
		panelBotones.add(botonSiguiente);

		panel.add(rejilla, BorderLayout.CENTER);
		panel.add(panelBotones, BorderLayout.SOUTH);
		return panel;
	}

	private void marcarHabitacion(int indice) {
		for (int i = 0; i < panelesHabitacion.length; i++) {
			if (i == indice) {
				panelesHabitacion[i].setBorder(bordeActivo);
			} else {
				panelesHabitacion[i].setBorder(bordeInactivo);
			}
		}
	}

	private JSpinner crearSpinnerFecha(Date fecha) {
		JSpinner sp = new JSpinner(new SpinnerDateModel(fecha, null, null, Calendar.DAY_OF_MONTH));
		sp.setEditor(new JSpinner.DateEditor(sp, "dd/MM/yyyy"));
		return sp;
	}

	private Date sumarDia(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();
	}

	private void activarNinos(boolean activo) {
		panelNinos.setEnabled(activo);
		etiquetaEdad.setEnabled(activo);
		spinnerEdad.setEnabled(activo);
		etiquetaExtra.setEnabled(activo);
		textoExtra.setEnabled(activo);
		if (!activo) {
			textoExtra.setText("");
		}
	}

	private void calcular() {
		Date entrada = (Date) spinnerEntrada.getValue();
		Date salida = (Date) spinnerSalida.getValue();
		long noches = ReglasReserva.calcularNoches(entrada, salida);

		if (noches <= 0) {
			textoNoches.setText("Fecha inválida");
		} else {
			textoNoches.setText(String.valueOf(noches));
		}

		int edad = (Integer) spinnerEdad.getValue();
		if (checkNinos.isSelected()) {
			textoExtra.setText(ReglasReserva.obtenerExtraNino(edad));
		}

		String tipo = (String) comboHabitacion.getSelectedItem();
		int numHab = (Integer) spinnerHabitaciones.getValue();
		boolean conNinos = checkNinos.isSelected();
		double total = ReglasReserva.calcularImporte(tipo, numHab, Math.max(1, noches), conNinos);

		if (total == (long) total) {
			textoImporte.setText(((long) total) + " €");
		} else {
			textoImporte.setText(String.format("%.2f €", total));
		}

		etiquetaPrioridad.setText("Prioridad: " + sliderPrioridad.getValue());
	}

	public String comprobarErrores() {
		Date entrada = (Date) spinnerEntrada.getValue();
		Date salida = (Date) spinnerSalida.getValue();
		if (ReglasReserva.calcularNoches(entrada, salida) <= 0) {
			return "- La fecha de salida debe ser posterior a la fecha de entrada.\n";
		}
		return "";
	}

	public void restablecer() {
		Date hoy = new Date();
		spinnerEntrada.setValue(hoy);
		spinnerSalida.setValue(sumarDia(hoy));
		comboHabitacion.setSelectedIndex(0);
		marcarHabitacion(0);
		spinnerHabitaciones.setValue(1);
		checkNinos.setSelected(false);
		spinnerEdad.setValue(0);
		activarNinos(false);
		sliderPrioridad.setValue(5);
		calcular();
	}

	public String getResumen() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date entrada = (Date) spinnerEntrada.getValue();
		Date salida = (Date) spinnerSalida.getValue();
		long noches = ReglasReserva.calcularNoches(entrada, salida);
		String tipo = (String) comboHabitacion.getSelectedItem();
		int numHab = (Integer) spinnerHabitaciones.getValue();
		boolean conNinos = checkNinos.isSelected();
		int edad = (Integer) spinnerEdad.getValue();

		StringBuilder sb = new StringBuilder();
		sb.append("Fecha entrada: ").append(sdf.format(entrada)).append("\n");
		sb.append("Fecha salida: ").append(sdf.format(salida)).append("\n");
		sb.append("Noches: ").append(noches).append("\n");
		sb.append("Tipo habitación: ").append(tipo).append("\n");
		sb.append("N.º habitaciones: ").append(numHab).append("\n");
		sb.append("Prioridad: ").append(sliderPrioridad.getValue()).append("\n");
		if (conNinos) {
			sb.append("Niños: Sí (Edad: ").append(edad).append(" - ").append(textoExtra.getText()).append(")\n");
		} else {
			sb.append("Niños: No\n");
		}
		sb.append("Importe reserva: ").append(textoImporte.getText());
		return sb.toString();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == comboHabitacion) {
			marcarHabitacion(comboHabitacion.getSelectedIndex());
		} else if (e.getSource() == botonAnterior) {
			int idx = (comboHabitacion.getSelectedIndex() + 2) % 3;
			comboHabitacion.setSelectedIndex(idx);
		} else if (e.getSource() == botonSiguiente) {
			int idx = (comboHabitacion.getSelectedIndex() + 1) % 3;
			comboHabitacion.setSelectedIndex(idx);
		}
		calcular();
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		calcular();
	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		activarNinos(checkNinos.isSelected());
		calcular();
	}
}