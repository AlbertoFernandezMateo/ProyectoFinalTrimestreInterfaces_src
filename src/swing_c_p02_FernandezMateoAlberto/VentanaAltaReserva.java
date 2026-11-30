package swing_c_p02_FernandezMateoAlberto;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class VentanaAltaReserva extends JDialog implements ActionListener {

    private PanelCabecera panelCabecera;
    private PanelDatosCliente panelDatosCliente;
    private PanelDatosReserva panelDatosReserva;
    private PanelResumen panelResumen;
    private JButton btnImprimir, btnNuevo, btnGuardar;
    private String ultimoResumenGenerado = "";

    public VentanaAltaReserva(JFrame padre, boolean modal, Image anagrama) {
        super(padre, "Alta Reservas", modal);
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        Rectangle areaUtil = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        this.setBounds(areaUtil);

        if (anagrama != null) {
            this.setIconImage(anagrama);
        }

        iniciar();
        this.setVisible(true);
    }

    private void cargarIcono(JButton boton, String ruta) {
        URL url = getClass().getResource(ruta);
        if (url != null) {
            Image img = new ImageIcon(url).getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            boton.setIcon(new ImageIcon(img));
        }
    }

    private void iniciar() {
        Container c = getContentPane();
        c.setLayout(new GridBagLayout());

        panelCabecera = new PanelCabecera("HOTEL GRAN HUERCAL DE ALMERIA");
        panelCabecera.setPreferredSize(new Dimension(0, 65));

        panelDatosCliente = new PanelDatosCliente();
        panelDatosReserva = new PanelDatosReserva();

        panelResumen = new PanelResumen();
        panelResumen.setPreferredSize(new Dimension(0, 120));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 6));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setPreferredSize(new Dimension(0, 48));

        btnImprimir = new JButton("Imprimir a Documento");
        btnImprimir.setMnemonic(KeyEvent.VK_P);
        btnImprimir.setToolTipText("Vuelca los datos al resumen si todo está correcto");
        cargarIcono(btnImprimir, "/recursos/imprimir.png");
        btnImprimir.addActionListener(this);

        btnNuevo = new JButton("Nuevo");
        btnNuevo.setMnemonic(KeyEvent.VK_U);
        btnNuevo.setToolTipText("Limpia campos y restablece valores por defecto");
        cargarIcono(btnNuevo, "/recursos/nuevo.png");
        btnNuevo.addActionListener(this);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setMnemonic(KeyEvent.VK_G);
        btnGuardar.setToolTipText("Guarda el resumen en un archivo de texto");
        cargarIcono(btnGuardar, "/recursos/guardar.png");
        btnGuardar.addActionListener(this);

        panelBotones.add(btnImprimir);
        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.BOTH;

        // Fila 0: Cabecera a todo el ancho
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        c.add(panelCabecera, gbc);

        // Fila 1 izquierda: Datos del cliente
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.38;
        gbc.weighty = 0.80;
        c.add(panelDatosCliente, gbc);

        // Fila 1 derecha: Datos de la reserva
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.62;
        gbc.weighty = 0.80;
        c.add(panelDatosReserva, gbc);

        // Fila 2: Resumen a todo el ancho
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.20;
        c.add(panelResumen, gbc);

        // Fila 3: Botones abajo siempre visibles
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        c.add(panelBotones, gbc);
    }

    private void imprimirResumen() {
        String erroresCliente = panelDatosCliente.validarTodoConMensaje();
        String erroresReserva = panelDatosReserva.comprobarErrores();
        String errores = erroresCliente + erroresReserva;

        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Revise los siguientes campos antes de imprimir:\n\n" + errores,
                    "Datos incompletos o incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        panelResumen.mostrarResumen(panelDatosCliente, panelDatosReserva);
        ultimoResumenGenerado = "=== DATOS DEL CLIENTE ===\n"
                + "Nombre: " + panelDatosCliente.getNombreTexto() + "\n"
                + "Apellidos: " + panelDatosCliente.getApellidosTexto() + "\n"
                + "DNI: " + panelDatosCliente.getDNITexto() + "\n"
                + "Teléfono: " + panelDatosCliente.getTelefonoTexto() + "\n\n"
                + "=== DATOS DE LA RESERVA ===\n"
                + panelDatosReserva.getResumenTexto();
    }

    private void limpiarTodo() {
        panelDatosCliente.limpiarCampos();
        panelDatosReserva.restablecerPorDefecto();
        panelResumen.borrarResumen();
        ultimoResumenGenerado = "";
        panelDatosCliente.enfocarNombre();
    }

    private void guardarEnArchivo() {
        if (ultimoResumenGenerado == null || ultimoResumenGenerado.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Primero pulsa 'Imprimir a Documento' para generar el resumen.",
                    "Sin resumen para guardar",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        FileDialog dialogo = new FileDialog(this, "Guardar resumen de reserva", FileDialog.SAVE);
        dialogo.setFile("reserva_hotel.txt");
        dialogo.setVisible(true);

        if (dialogo.getFile() != null) {
            File archivo = new File(dialogo.getDirectory(), dialogo.getFile());
            try {
                FileWriter fw = new FileWriter(archivo);
                PrintWriter pw = new PrintWriter(fw);
                pw.print(ultimoResumenGenerado);
                pw.close();
                fw.close();
                JOptionPane.showMessageDialog(
                        this,
                        "Reserva guardada correctamente en:\n" + archivo.getAbsolutePath(),
                        "Guardado",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo guardar el archivo:\n" + ex.getMessage(),
                        "Error al guardar",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnImprimir) {
            imprimirResumen();
        } else if (e.getSource() == btnNuevo) {
            limpiarTodo();
        } else if (e.getSource() == btnGuardar) {
            guardarEnArchivo();
        }
    }
}