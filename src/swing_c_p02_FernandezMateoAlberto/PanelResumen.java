package swing_c_p02_FernandezMateoAlberto;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;

public class PanelResumen extends JPanel {

    private JTabbedPane tabs;
    private JTextArea textoCliente;
    private JTextArea textoReserva;
    private String resumenCompleto = "";

    public PanelResumen() {
        this.setLayout(new BorderLayout());
        this.setBorder(new TitledBorder("Resumen"));

        tabs = new JTabbedPane();
        textoCliente = crearArea();
        textoReserva = crearArea();

        tabs.addTab("Cliente", new JScrollPane(textoCliente));
        tabs.addTab("Reserva", new JScrollPane(textoReserva));

        this.add(tabs, BorderLayout.CENTER);
    }

    private JTextArea crearArea() {
        JTextArea area = new JTextArea(4, 40);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    public void mostrar(PanelDatosCliente cliente, PanelDatosReserva reserva) {
        String datosCli = "Nombre: " + cliente.getNombre() + "\n"
                + "Apellidos: " + cliente.getApellidos() + "\n"
                + "DNI: " + cliente.getDni() + "\n"
                + "Teléfono: " + cliente.getTelefono();

        String datosRes = reserva.getResumen();

        textoCliente.setText(datosCli);
        textoReserva.setText(datosRes);
        resumenCompleto = "=== CLIENTE ===\n" + datosCli + "\n\n=== RESERVA ===\n" + datosRes;
    }

    public void borrar() {
        textoCliente.setText("");
        textoReserva.setText("");
        resumenCompleto = "";
        tabs.setSelectedIndex(0);
    }

    public String getTexto() {
        return resumenCompleto;
    }
}