package swing_c_p02_FernandezMateoAlberto;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

public class PanelDatosCliente extends JPanel {

    private JTextField textoNombre, textoApellidos, textoDni, textoTelefono;
    private Border bordeNormal, bordeValido, bordeError;

    public PanelDatosCliente() {
        this.setLayout(new GridBagLayout());
        this.setBorder(new TitledBorder("Datos del Cliente"));

        bordeNormal = new JTextField().getBorder();
        bordeValido = BorderFactory.createLineBorder(new Color(0, 153, 51), 2);
        bordeError = BorderFactory.createLineBorder(Color.RED, 2);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel etiquetaNombre = new JLabel("Nombre:");
        etiquetaNombre.setDisplayedMnemonic('N');
        textoNombre = new JTextField();
        etiquetaNombre.setLabelFor(textoNombre);

        JLabel etiquetaApellidos = new JLabel("Apellidos:");
        etiquetaApellidos.setDisplayedMnemonic('A');
        textoApellidos = new JTextField();
        etiquetaApellidos.setLabelFor(textoApellidos);

        JLabel etiquetaDni = new JLabel("DNI:");
        etiquetaDni.setDisplayedMnemonic('D');
        textoDni = new JTextField();
        etiquetaDni.setLabelFor(textoDni);

        JLabel etiquetaTelefono = new JLabel("Teléfono:");
        etiquetaTelefono.setDisplayedMnemonic('T');
        textoTelefono = new JTextField();
        etiquetaTelefono.setLabelFor(textoTelefono);

        configurarFoco();

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        this.add(etiquetaNombre, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        this.add(textoNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        this.add(etiquetaApellidos, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        this.add(textoApellidos, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        this.add(etiquetaDni, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        this.add(textoDni, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.0;
        this.add(etiquetaTelefono, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        this.add(textoTelefono, gbc);
    }

    private void configurarFoco() {
        textoNombre.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (getNombre().isEmpty()) {
                    textoNombre.setBorder(bordeError);
                } else {
                    textoNombre.setBorder(bordeValido);
                }
            }
        });
        textoApellidos.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (getApellidos().isEmpty()) {
                    textoApellidos.setBorder(bordeError);
                } else {
                    textoApellidos.setBorder(bordeValido);
                }
            }
        });
        textoDni.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (ReglasReserva.validarDni(getDni())) {
                    textoDni.setBorder(bordeValido);
                } else {
                    textoDni.setBorder(bordeError);
                }
            }
        });
        textoTelefono.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (ReglasReserva.validarTelefono(getTelefono())) {
                    textoTelefono.setBorder(bordeValido);
                } else {
                    textoTelefono.setBorder(bordeError);
                }
            }
        });
    }

    public String validar() {
        StringBuilder sb = new StringBuilder();
        if (getNombre().isEmpty()) {
            textoNombre.setBorder(bordeError);
            sb.append("- El nombre es obligatorio.\n");
        } else {
            textoNombre.setBorder(bordeValido);
        }
        if (getApellidos().isEmpty()) {
            textoApellidos.setBorder(bordeError);
            sb.append("- Los apellidos son obligatorios.\n");
        } else {
            textoApellidos.setBorder(bordeValido);
        }
        if (!ReglasReserva.validarDni(getDni())) {
            textoDni.setBorder(bordeError);
            sb.append("- El DNI debe tener 8 números y su letra correcta.\n");
        } else {
            textoDni.setBorder(bordeValido);
        }
        if (!ReglasReserva.validarTelefono(getTelefono())) {
            textoTelefono.setBorder(bordeError);
            sb.append("- El teléfono debe tener 9 dígitos numéricos.\n");
        } else {
            textoTelefono.setBorder(bordeValido);
        }
        return sb.toString();
    }

    public void limpiar() {
        textoNombre.setText("");
        textoApellidos.setText("");
        textoDni.setText("");
        textoTelefono.setText("");
        textoNombre.setBorder(bordeNormal);
        textoApellidos.setBorder(bordeNormal);
        textoDni.setBorder(bordeNormal);
        textoTelefono.setBorder(bordeNormal);
    }

    public void enfocarNombre() {
        textoNombre.requestFocusInWindow();
    }

    public String getNombre() { return textoNombre.getText().trim(); }
    public String getApellidos() { return textoApellidos.getText().trim(); }
    public String getDni() { return textoDni.getText().trim(); }
    public String getTelefono() { return textoTelefono.getText().trim(); }
}