package swing_c_p02_FernandezMateoAlberto;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class PanelDatosReserva extends JPanel implements ActionListener, ChangeListener {
	private JSpinner spinnerEntrada, spinnerSalida, spinnerHabitaciones, spinnerEdadNinos;
	private JTextField txtNoches, txtExtrasNinos, txtImporte;
	private JComboBox<String> comboTipoHabitacion;
	private JCheckBox checkNinos;
	private JPanel panelExtrasNinos, panelImagenes;
	private JButton btnAnterior, btnSiguiente;
	private JLabel[] lblFotos;
	private final String[] tipos = {"Simple", "Doble", "Suite"};
	private final String[] ficherosFotos = {
			"/recursos/simple.png",
			"/recursos/doble.png",
			"/recursos/suite.png"
	};
	private int indiceSeleccion = 0;

	// Componente adicional (apartado 2.7): JSlider
	private JSlider sliderPrioridad;
	private JLabel lblPrioridad;

	private int nochesActuales = 0;
	private int importeActual = 0;
	private boolean fechasCorrectas = false;

	public PanelDatosReserva() {
		this.setLayout(new GridBagLayout());
		this.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Color.GRAY, 1),
				"Datos de la Reserva",
				TitledBorder.LEFT,
				TitledBorder.TOP
		));
		crearComponentes();
		montarComponentes();
		registrarEventos();
		restablecerPorDefecto();
	}

	private void crearComponentes() {
		Date hoy = ReglasReserva.inicioDia(new Date());

		spinnerEntrada = new JSpinner(new SpinnerDateModel(hoy, null, null, Calendar.DAY_OF_MONTH));
		spinnerEntrada.setEditor(new JSpinner.DateEditor(spinnerEntrada, "dd/MM/yyyy"));
		spinnerEntrada.setToolTipText("Fecha de entrada (por defecto hoy; no puede ser anterior a hoy)");

		spinnerSalida = new JSpinner(new SpinnerDateModel(ReglasReserva.sumarDias(hoy, 1), null, null, Calendar.DAY_OF_MONTH));
		spinnerSalida.setEditor(new JSpinner.DateEditor(spinnerSalida, "dd/MM/yyyy"));
		spinnerSalida.setToolTipText("Fecha de salida (por defecto mañana; debe ser posterior a la entrada)");

		txtNoches = new JTextField(6);
		txtNoches.setEditable(false);
		txtNoches.setToolTipText("Número de noches calculado automáticamente");

		comboTipoHabitacion = new JComboBox<>(tipos);
		comboTipoHabitacion.setToolTipText("Simple: 50 €/noche | Doble: 75 €/noche | Suite: 125 €/noche");

		spinnerHabitaciones = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
		spinnerHabitaciones.setToolTipText("Número de habitaciones (entre 1 y 50)");

		checkNinos = new JCheckBox("¿Niños?");
		checkNinos.setMnemonic('I');
		checkNinos.setToolTipText("Activa el panel Extras Niños (+20 € por noche y reserva)");

		panelExtrasNinos = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelExtrasNinos.setBorder(BorderFactory.createTitledBorder("Extras Niños"));
		spinnerEdadNinos = new JSpinner(new SpinnerNumberModel(0, 0, 14, 1));
		spinnerEdadNinos.setToolTipText("Edad del niño (0 a 14 años)");
		txtExtrasNinos = new JTextField(20);
		txtExtrasNinos.setEditable(false);
		txtExtrasNinos.setToolTipText("Extra asignado según edad");
		panelExtrasNinos.add(new JLabel("Edad:"));
		panelExtrasNinos.add(spinnerEdadNinos);
		panelExtrasNinos.add(new JLabel("Extra:"));
		panelExtrasNinos.add(txtExtrasNinos);

		// Panel de imágenes con las 3 habitaciones mostradas a la vez + Anterior / Siguiente
		panelImagenes = new JPanel(new BorderLayout());
		panelImagenes.setBorder(BorderFactory.createTitledBorder("Imágenes de las habitaciones"));

		JPanel filaFotos = new JPanel(new GridLayout(1, 3, 6, 6));
		lblFotos = new JLabel[3];
		for (int i = 0; i < 3; i++) {
			JLabel lbl = new JLabel(tipos[i], SwingConstants.CENTER);
			lbl.setVerticalTextPosition(SwingConstants.BOTTOM);
			lbl.setHorizontalTextPosition(SwingConstants.CENTER);
			lbl.setOpaque(true);
			lbl.setBackground(Color.WHITE);
			lbl.setToolTipText("Habitación " + tipos[i]);
			URL url = getClass().getResource(ficherosFotos[i]);
			if (url != null) {
				lbl.setIcon(new ImageIcon(url));
			}
			lblFotos[i] = lbl;
			filaFotos.add(lbl);
		}

		JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
		btnAnterior = new JButton("Anterior");
		btnAnterior.setToolTipText("Seleccionar habitación anterior");
		btnSiguiente = new JButton("Siguiente");
		btnSiguiente.setToolTipText("Seleccionar habitación siguiente");
		filaBotones.add(btnAnterior);
		filaBotones.add(btnSiguiente);

		panelImagenes.add(filaFotos, BorderLayout.CENTER);
		panelImagenes.add(filaBotones, BorderLayout.SOUTH);

		txtImporte = new JTextField(10);
		txtImporte.setEditable(false);
		txtImporte.setToolTipText("Importe total de la reserva en euros");

		// JSlider (apartado 2.7)
		sliderPrioridad = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);
		sliderPrioridad.setMajorTickSpacing(1);
		sliderPrioridad.setPaintTicks(true);
		sliderPrioridad.setPaintLabels(true);
		sliderPrioridad.setToolTipText("Selecciona la prioridad de atención de la reserva (1 a 10)");
		lblPrioridad = new JLabel("Prioridad: 5");
	}

	private void montarComponentes() {
		Insets ins = new Insets(3, 6, 3, 6);

		JLabel lblEntrada = new JLabel("Fecha entrada:");
		lblEntrada.setDisplayedMnemonic('E');
		lblEntrada.setLabelFor(spinnerEntrada);

		JLabel lblSalida = new JLabel("Fecha salida:");
		lblSalida.setDisplayedMnemonic('S');
		lblSalida.setLabelFor(spinnerSalida);

		JLabel lblNoches = new JLabel("Noches:");
		lblNoches.setLabelFor(txtNoches);

		JLabel lblTipo = new JLabel("Tipo habitación:");
		lblTipo.setDisplayedMnemonic('H');
		lblTipo.setLabelFor(comboTipoHabitacion);

		JLabel lblNumHab = new JLabel("N.º habitaciones:");
		lblNumHab.setLabelFor(spinnerHabitaciones);

		JLabel lblImporte = new JLabel("Importe reserva:");
		lblImporte.setLabelFor(txtImporte);

		addComp(lblEntrada, 0, 0, 1, 0, GridBagConstraints.NONE, ins);
		addComp(spinnerEntrada, 1, 0, 1, 1, GridBagConstraints.HORIZONTAL, ins);
		addComp(lblSalida, 2, 0, 1, 0, GridBagConstraints.NONE, ins);
		addComp(spinnerSalida, 3, 0, 1, 1, GridBagConstraints.HORIZONTAL, ins);
		addComp(lblNoches, 4, 0, 1, 0, GridBagConstraints.NONE, ins);
		addComp(txtNoches, 5, 0, 1, 1, GridBagConstraints.HORIZONTAL, ins);

		addComp(lblTipo, 0, 1, 1, 0, GridBagConstraints.NONE, ins);
		addComp(comboTipoHabitacion, 1, 1, 1, 1, GridBagConstraints.HORIZONTAL, ins);
		addComp(lblNumHab, 2, 1, 1, 0, GridBagConstraints.NONE, ins);
		addComp(spinnerHabitaciones, 3, 1, 1, 1, GridBagConstraints.HORIZONTAL, ins);
		addComp(checkNinos, 4, 1, 2, 0, GridBagConstraints.NONE, ins);

		GridBagConstraints gbcExtras = new GridBagConstraints(0, 2, 3, 1, 1, 0,
				GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, ins, 0, 0);
		this.add(panelExtrasNinos, gbcExtras);

		GridBagConstraints gbcFotos = new GridBagConstraints(3, 2, 3, 2, 1, 1,
				GridBagConstraints.CENTER, GridBagConstraints.BOTH, ins, 0, 0);
		this.add(panelImagenes, gbcFotos);

		addComp(lblImporte, 0, 3, 1, 0, GridBagConstraints.NONE, ins);
		addComp(txtImporte, 1, 3, 2, 1, GridBagConstraints.HORIZONTAL, ins);

		JPanel panelSlider = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelSlider.add(lblPrioridad);
		panelSlider.add(sliderPrioridad);
		GridBagConstraints gbcSlider = new GridBagConstraints(0, 4, 6, 1, 1, 0,
				GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, ins, 0, 0);
		this.add(panelSlider, gbcSlider);
	}

	private void addComp(Component c, int x, int y, int w, double wx, int fill, Insets ins) {
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = x;
		gbc.gridy = y;
		gbc.gridwidth = w;
		gbc.gridheight = 1;
		gbc.weightx = wx;
		gbc.weighty = 0;
		gbc.fill = fill;
		gbc.insets = ins;
		this.add(c, gbc);
	}

	private void registrarEventos() {
		spinnerEntrada.addChangeListener(this);
		spinnerSalida.addChangeListener(this);
		spinnerHabitaciones.addChangeListener(this);
		spinnerEdadNinos.addChangeListener(this);
		comboTipoHabitacion.addActionListener(this);
		checkNinos.addActionListener(this);
		btnAnterior.addActionListener(this);
		btnSiguiente.addActionListener(this);
		sliderPrioridad.addChangeListener(this);
	}

	private void actualizarExtrasNinos() {
		boolean marcados = checkNinos.isSelected();
		panelExtrasNinos.setEnabled(marcados);
		spinnerEdadNinos.setEnabled(marcados);
		txtExtrasNinos.setEnabled(marcados);

		if (!marcados) {
			txtExtrasNinos.setText("");
			return;
		}
		int edad = (Integer) spinnerEdadNinos.getValue();
		txtExtrasNinos.setText(ReglasReserva.obtenerExtraPorEdad(edad));
	}

	private void marcarFotoActiva() {
		for (int i = 0; i < lblFotos.length; i++) {
			boolean activa = (i == indiceSeleccion);
			lblFotos[i].setBorder(BorderFactory.createLineBorder(
					activa ? Color.BLUE : Color.LIGHT_GRAY,
					activa ? 3 : 1
			));
		}
	}

	public void actualizarCalculos() {
		actualizarExtrasNinos();

		Date entrada = (Date) spinnerEntrada.getValue();
		Date salida = (Date) spinnerSalida.getValue();

		fechasCorrectas = ReglasReserva.sonFechasValidas(entrada, salida);
		if (!fechasCorrectas) {
			nochesActuales = 0;
			importeActual = 0;
			txtNoches.setText("");
			txtImporte.setText("");
			return;
		}

		nochesActuales = ReglasReserva.calcularNoches(entrada, salida);
		String tipo = (String) comboTipoHabitacion.getSelectedItem();
		int numHab = (Integer) spinnerHabitaciones.getValue();
		boolean conNinos = checkNinos.isSelected();

		importeActual = ReglasReserva.calcularImporte(tipo, numHab, conNinos, nochesActuales);
		txtNoches.setText(String.valueOf(nochesActuales));
		txtImporte.setText(importeActual + " €");
	}

	public String comprobarErrores() {
		actualizarCalculos();
		StringBuilder sb = new StringBuilder();

		Date hoy = ReglasReserva.inicioDia(new Date());
		Date fEntrada = ReglasReserva.inicioDia((Date) spinnerEntrada.getValue());
		Date fSalida = ReglasReserva.inicioDia((Date) spinnerSalida.getValue());

		if (fEntrada.before(hoy)) {
			sb.append("- Fecha de entrada: no puede ser anterior a la fecha actual.\n");
		}
		if (!fSalida.after(fEntrada)) {
			sb.append("- Fecha de salida: debe ser posterior a la fecha de entrada.\n");
		}
		int habs = (Integer) spinnerHabitaciones.getValue();
		if (habs < 1 || habs > 50) {
			sb.append("- N.º de habitaciones: debe estar entre 1 y 50.\n");
		}
		if (checkNinos.isSelected()) {
			int edad = (Integer) spinnerEdadNinos.getValue();
			if (!ReglasReserva.esEdadNinoValida(edad)) {
				sb.append("- Edad de niños: debe estar entre 0 y 14.\n");
			}
		}
		return sb.toString();
	}

	public void restablecerPorDefecto() {
		Date hoy = ReglasReserva.inicioDia(new Date());
		spinnerEntrada.setValue(hoy);
		spinnerSalida.setValue(ReglasReserva.sumarDias(hoy, 1));
		comboTipoHabitacion.setSelectedIndex(0);
		indiceSeleccion = 0;
		marcarFotoActiva();
		spinnerHabitaciones.setValue(1);
		checkNinos.setSelected(false);
		spinnerEdadNinos.setValue(0);
		txtExtrasNinos.setText("");
		sliderPrioridad.setValue(5);
		lblPrioridad.setText("Prioridad: 5");
		actualizarCalculos();
	}

	public String getResumenTexto() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String fEnt = sdf.format((Date) spinnerEntrada.getValue());
		String fSal = sdf.format((Date) spinnerSalida.getValue());
		String extras = checkNinos.isSelected()
				? "Edad " + spinnerEdadNinos.getValue() + " -> " + txtExtrasNinos.getText()
				: "Sin niños";

		return "Fecha entrada: " + fEnt + "\n"
				+ "Fecha salida: " + fSal + "\n"
				+ "Número de noches: " + txtNoches.getText() + "\n"
				+ "Tipo de habitación: " + comboTipoHabitacion.getSelectedItem() + "\n"
				+ "Número de habitaciones: " + spinnerHabitaciones.getValue() + "\n"
				+ "Extras: " + extras + "\n"
				+ "Importe: " + txtImporte.getText() + "\n"
				+ "Prioridad: " + sliderPrioridad.getValue() + "/10";
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if (e.getSource() == sliderPrioridad) {
			lblPrioridad.setText("Prioridad: " + sliderPrioridad.getValue());
			return;
		}
		actualizarCalculos();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == comboTipoHabitacion) {
			indiceSeleccion = comboTipoHabitacion.getSelectedIndex();
			marcarFotoActiva();
			actualizarCalculos();
		} else if (e.getSource() == btnAnterior) {
			indiceSeleccion = (indiceSeleccion - 1 + tipos.length) % tipos.length;
			comboTipoHabitacion.setSelectedIndex(indiceSeleccion);
			marcarFotoActiva();
			actualizarCalculos();
		} else if (e.getSource() == btnSiguiente) {
			indiceSeleccion = (indiceSeleccion + 1) % tipos.length;
			comboTipoHabitacion.setSelectedIndex(indiceSeleccion);
			marcarFotoActiva();
			actualizarCalculos();
		} else if (e.getSource() == checkNinos) {
			actualizarCalculos();
		}
	}
}