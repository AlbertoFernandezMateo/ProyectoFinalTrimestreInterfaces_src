package swing_c_p02_FernandezMateoAlberto;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class PanelDatosCliente extends JPanel implements ActionListener, FocusListener {
    private GridBagLayout layout;
    private GridBagConstraints constraints;
    private JTextField Nombre, Apellidos, DNI, Telefono;
    private JLabel lblNombre, lblApellidos, lblDNI, lblTelefono;

    public PanelDatosCliente() {
        iniciarDatosCliente();
        agregarCampos();
        configurarCampos();
        Nombre.addFocusListener(this);
        Apellidos.addFocusListener(this);
        DNI.addFocusListener(this);
        Telefono.addFocusListener(this);
    }

    private void iniciarDatosCliente() {
        layout = new GridBagLayout();
        this.setLayout(layout);
        this.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                "Datos del Cliente",
                TitledBorder.LEFT,
                TitledBorder.TOP
        ));

        lblNombre = new JLabel("Nombre:");
        lblNombre.setDisplayedMnemonic('N');
        Nombre = new JTextField(20);
        Nombre.setToolTipText("Introduce el nombre del cliente");
        lblNombre.setLabelFor(Nombre);

        lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setDisplayedMnemonic('P');
        Apellidos = new JTextField(25);
        Apellidos.setToolTipText("Introduce los apellidos del cliente");
        lblApellidos.setLabelFor(Apellidos);

        lblDNI = new JLabel("DNI:");
        lblDNI.setDisplayedMnemonic('D');
        DNI = new JTextField(12);
        DNI.setToolTipText("8 números y 1 letra (ej. 12345678A)");
        lblDNI.setLabelFor(DNI);

        lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setDisplayedMnemonic('T');
        Telefono = new JTextField(12);
        Telefono.setToolTipText("9 dígitos numéricos");
        lblTelefono.setLabelFor(Telefono);
    }

    private void agregarCampos() {
        Insets insert = new Insets(4, 6, 4, 6);

        constraints = new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, insert, 0, 0);
        layout.setConstraints(lblNombre, constraints);
        this.add(lblNombre);

        constraints = new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, insert, 0, 0);
        layout.setConstraints(Nombre, constraints);
        this.add(Nombre);

        constraints = new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, insert, 0, 0);
        layout.setConstraints(lblApellidos, constraints);
        this.add(lblApellidos);

        constraints = new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, insert, 0, 0);
        layout.setConstraints(Apellidos, constraints);
        this.add(Apellidos);

        constraints = new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, insert, 0, 0);
        layout.setConstraints(lblDNI, constraints);
        this.add(lblDNI);

        constraints = new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, insert, 0, 0);
        layout.setConstraints(DNI, constraints);
        this.add(DNI);

        constraints = new GridBagConstraints(0, 3, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE, insert, 0, 0);
        layout.setConstraints(lblTelefono, constraints);
        this.add(lblTelefono);

        constraints = new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, insert, 0, 0);
        layout.setConstraints(Telefono, constraints);
        this.add(Telefono);
    }

    private void configurarCampos() {
        Nombre.addActionListener(this);
        Apellidos.addActionListener(this);
        DNI.addActionListener(this);
        Telefono.addActionListener(this);
    }

    public boolean validarNombre() {
        boolean valido = !Nombre.getText().trim().isEmpty();
        Nombre.setBorder(BorderFactory.createLineBorder(valido ? new Color(0, 128, 0) : Color.RED, 2));
        return valido;
    }

    public boolean validarApellidos() {
        boolean valido = !Apellidos.getText().trim().isEmpty();
        Apellidos.setBorder(BorderFactory.createLineBorder(valido ? new Color(0, 128, 0) : Color.RED, 2));
        return valido;
    }

    public boolean verificadorDNI() {
        boolean valido = ReglasReserva.esDniValido(DNI.getText());
        DNI.setBorder(BorderFactory.createLineBorder(valido ? new Color(0, 128, 0) : Color.RED, 2));
        return valido;
    }

    public boolean verificadorTelefono() {
        boolean valido = ReglasReserva.esTelefonoValido(Telefono.getText());
        Telefono.setBorder(BorderFactory.createLineBorder(valido ? new Color(0, 128, 0) : Color.RED, 2));
        return valido;
    }

    public String validarTodoConMensaje() {
        StringBuilder errores = new StringBuilder();
        if (!validarNombre()) {
            errores.append("- Nombre: obligatorio.\n");
        }
        if (!validarApellidos()) {
            errores.append("- Apellidos: obligatorios.\n");
        }
        if (!verificadorDNI()) {
            errores.append("- DNI: debe tener 8 números y 1 letra (ej. 12345678A).\n");
        }
        if (!verificadorTelefono()) {
            errores.append("- Teléfono: debe tener exactamente 9 dígitos.\n");
        }
        return errores.toString();
    }

    public void limpiarCampos() {
        Nombre.setText("");
        Apellidos.setText("");
        DNI.setText("");
        Telefono.setText("");
        Nombre.setBorder(UIManager.getBorder("TextField.border"));
        Apellidos.setBorder(UIManager.getBorder("TextField.border"));
        DNI.setBorder(UIManager.getBorder("TextField.border"));
        Telefono.setBorder(UIManager.getBorder("TextField.border"));
    }

    public void enfocarNombre() {
        Nombre.requestFocusInWindow();
    }

    public String getNombreTexto() {
        return Nombre.getText().trim();
    }

    public String getApellidosTexto() {
        return Apellidos.getText().trim();
    }

    public String getDNITexto() {
        return DNI.getText().trim();
    }

    public String getTelefonoTexto() {
        return Telefono.getText().trim();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Nombre) {
            validarNombre();
        } else if (e.getSource() == Apellidos) {
            validarApellidos();
        } else if (e.getSource() == DNI) {
            verificadorDNI();
        } else if (e.getSource() == Telefono) {
            verificadorTelefono();
        }
    }

    @Override
    public void focusGained(FocusEvent e) {
        if (e.getSource() == Telefono) {
            Telefono.setBorder(BorderFactory.createLineBorder(verificadorTelefono() ? new Color(0, 128, 0) : Color.RED, 2));
        } else if (e.getSource() == DNI) {
            DNI.setBorder(BorderFactory.createLineBorder(verificadorDNI() ? new Color(0, 128, 0) : Color.RED, 2));
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (e.getSource() == Telefono) {
            verificadorTelefono();
        } else if (e.getSource() == DNI) {
            verificadorDNI();
        } else if (e.getSource() == Nombre) {
            validarNombre();
        } else if (e.getSource() == Apellidos) {
            validarApellidos();
        }
    }
}