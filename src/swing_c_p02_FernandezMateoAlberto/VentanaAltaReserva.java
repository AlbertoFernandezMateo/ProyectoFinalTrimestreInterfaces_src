package swing_c_p02_FernandezMateoAlberto;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;

public class VentanaAltaReserva extends JDialog implements ActionListener {

    private PanelCabecera panelCabecera;
    private PanelDatosCliente panelCliente;
    private PanelDatosReserva panelReserva;
    private PanelResumen panelResumen;
    private JButton botonImprimir, botonNuevo, botonGuardar;
    private String textoResumen = "";

    public VentanaAltaReserva(JFrame padre, boolean modal, Image icono) {
        super(padre, "Alta Reservas", modal);
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(pantalla.width, pantalla.height - 45);
        this.setLocation(0, 0);

        if (icono != null) {
            this.setIconImage(icono);
        }

        iniciar();
        this.setVisible(true);
    }

    private void iniciar() {
        JPanel panelPrincipal = new JPanel(new GridBagLayout());

        panelCabecera = new PanelCabecera("HOTEL GRAN HUERCAL DE ALMERIA");
        panelCliente = new PanelDatosCliente();
        panelReserva = new PanelDatosReserva();
        panelResumen = new PanelResumen();

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        panelBotones.setBorder(BorderFactory.createEtchedBorder());

        botonImprimir = new JButton("Imprimir a Documento");
        botonImprimir.setMnemonic(KeyEvent.VK_P);
        URL urlImprimir = getClass().getResource("/recursos/imprimir.png");
        if (urlImprimir != null) {
            botonImprimir.setIcon(new ImageIcon(urlImprimir));
        }
        botonImprimir.addActionListener(this);

        botonNuevo = new JButton("Nuevo");
        botonNuevo.setMnemonic(KeyEvent.VK_U);
        URL urlNuevo = getClass().getResource("/recursos/nuevo.png");
        if (urlNuevo != null) {
            botonNuevo.setIcon(new ImageIcon(urlNuevo));
        }
        botonNuevo.addActionListener(this);

        botonGuardar = new JButton("Guardar");
        botonGuardar.setMnemonic(KeyEvent.VK_G);
        URL urlGuardar = getClass().getResource("/recursos/guardar.png");
        if (urlGuardar != null) {
            botonGuardar.setIcon(new ImageIcon(urlGuardar));
        }
        botonGuardar.addActionListener(this);

        getRootPane().setDefaultButton(botonImprimir);

        panelBotones.add(botonImprimir);
        panelBotones.add(botonNuevo);
        panelBotones.add(botonGuardar);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.weightx = 1.0; gbc.weighty = 0.0;
        panelPrincipal.add(panelCabecera, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.weightx = 0.34; gbc.weighty = 0.72;
        panelPrincipal.add(panelCliente, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.weightx = 0.66; gbc.weighty = 0.72;
        panelPrincipal.add(panelReserva, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.weightx = 1.0; gbc.weighty = 0.28;
        panelPrincipal.add(panelResumen, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.weightx = 1.0; gbc.weighty = 0.0;
        panelPrincipal.add(panelBotones, gbc);

        this.setContentPane(panelPrincipal);
    }

    private void imprimir() {
        String errores = panelCliente.validar() + panelReserva.comprobarErrores();
        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Revise los siguientes campos antes de imprimir:\n\n" + errores,
                    "Datos incompletos o incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        panelResumen.mostrar(panelCliente, panelReserva);
        textoResumen = panelResumen.getTexto();
    }

    private void limpiar() {
        panelCliente.limpiar();
        panelReserva.restablecer();
        panelResumen.borrar();
        textoResumen = "";
        panelCliente.enfocarNombre();
    }

    private void guardar() {
        if (textoResumen == null || textoResumen.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Primero pulsa 'Imprimir a Documento' para generar el resumen.",
                    "Sin resumen para guardar",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar resumen de reserva");
        selector.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));

        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(
                    this,
                    "Registro guardado correctamente en:\n" + selector.getSelectedFile().getAbsolutePath(),
                    "Guardado",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonImprimir) {
            imprimir();
        } else if (e.getSource() == botonNuevo) {
            limpiar();
        } else if (e.getSource() == botonGuardar) {
            guardar();
        }
    }
}