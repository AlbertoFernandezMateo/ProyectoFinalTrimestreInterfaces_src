package swing_c_p02_FernandezMateoAlberto;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class PanelResumen extends JPanel {
    private JTabbedPane tabbedPane;
    private JTextArea txtResumenCliente, txtResumenReserva;

    public PanelResumen() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                "Resumen",
                TitledBorder.LEFT,
                TitledBorder.TOP
        ));

        tabbedPane = new JTabbedPane();
        txtResumenCliente = new JTextArea(5, 30);
        txtResumenCliente.setEditable(false);

        txtResumenReserva = new JTextArea(5, 30);
        txtResumenReserva.setEditable(false);

        tabbedPane.addTab("Cliente", new JScrollPane(txtResumenCliente));
        tabbedPane.addTab("Reserva", new JScrollPane(txtResumenReserva));
        this.add(tabbedPane, BorderLayout.CENTER);
    }

    public void mostrarResumen(PanelDatosCliente cliente, PanelDatosReserva reserva) {
        String infoCliente = "Nombre: " + cliente.getNombreTexto() + "\n"
                + "Apellidos: " + cliente.getApellidosTexto() + "\n"
                + "DNI: " + cliente.getDNITexto() + "\n"
                + "Teléfono: " + cliente.getTelefonoTexto();

        txtResumenCliente.setText(infoCliente);
        txtResumenReserva.setText(reserva.getResumenTexto());
    }

    public void borrarResumen() {
        txtResumenCliente.setText("");
        txtResumenReserva.setText("");
    }
}