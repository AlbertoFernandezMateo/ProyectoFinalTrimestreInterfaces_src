package swing_c_p02_FernandezMateoAlberto;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.KeyStroke;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private JMenuBar barraMenu;
    private JMenu archivo, registro, ayuda;
    private JMenuItem itemAbrir, itemGuardar, itemSalir, itemAlta, itemBaja, itemAcerca;
    private JButton botonAlta, botonBaja;
    private Image iconoVentana;

    public VentanaPrincipal() {
        super("Gestion Hotel Gran Huercal de Almeria");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(950, 620);
        this.setLocationRelativeTo(null);

        URL urlIcono = getClass().getResource("/recursos/logo_hotel.png");
        if (urlIcono != null) {
            iconoVentana = new ImageIcon(urlIcono).getImage();
            this.setIconImage(iconoVentana);
        }

        iniciarMenu();
        iniciarContenido();

        this.setVisible(true);
    }

    private void iniciarMenu() {
        barraMenu = new JMenuBar();
        archivo = new JMenu("Archivo");
        registro = new JMenu("Registro");
        ayuda = new JMenu("Ayuda");

        itemAbrir = new JMenuItem("Abrir");
        itemGuardar = new JMenuItem("Guardar");
        itemSalir = new JMenuItem("Salir");
        itemAlta = new JMenuItem("Alta Reservas");
        itemBaja = new JMenuItem("Baja Reservas");
        itemAcerca = new JMenuItem("Acerca de...");

        archivo.setMnemonic(KeyEvent.VK_A);
        registro.setMnemonic(KeyEvent.VK_R);
        ayuda.setMnemonic(KeyEvent.VK_Y);

        itemAbrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        itemGuardar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, InputEvent.CTRL_DOWN_MASK));
        itemSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        itemAlta.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        itemBaja.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, InputEvent.CTRL_DOWN_MASK));
        itemAcerca.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));

        barraMenu.add(archivo);
        barraMenu.add(registro);
        barraMenu.add(ayuda);

        archivo.add(itemAbrir);
        archivo.add(itemGuardar);
        archivo.addSeparator();
        archivo.add(itemSalir);

        registro.add(itemAlta);
        registro.add(new JSeparator());
        registro.add(itemBaja);

        ayuda.add(itemAcerca);

        itemAbrir.addActionListener(this);
        itemGuardar.addActionListener(this);
        itemSalir.addActionListener(this);
        itemAlta.addActionListener(this);
        itemBaja.addActionListener(this);
        itemAcerca.addActionListener(this);

        this.setJMenuBar(barraMenu);
    }

    private void iniciarContenido() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        JPanel panelCentro = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 20, 0, 20);

        botonAlta = new JButton("Boton Alta Reserva");
        botonAlta.setPreferredSize(new Dimension(260, 75));
        botonAlta.setMnemonic(KeyEvent.VK_A);
        URL urlAlta = getClass().getResource("/recursos/alta.png");
        if (urlAlta != null) {
            botonAlta.setIcon(new ImageIcon(urlAlta));
        }
        botonAlta.addActionListener(this);

        botonBaja = new JButton("Boton Baja Reserva");
        botonBaja.setPreferredSize(new Dimension(260, 75));
        botonBaja.setMnemonic(KeyEvent.VK_B);
        URL urlBaja = getClass().getResource("/recursos/baja.png");
        if (urlBaja != null) {
            botonBaja.setIcon(new ImageIcon(urlBaja));
        }
        botonBaja.addActionListener(this);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelCentro.add(botonAlta, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        panelCentro.add(botonBaja, gbc);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        this.setContentPane(panelPrincipal);
    }

    private void abrirArchivoNativo() {
        FileDialog dialogo = new FileDialog(this, "Abrir archivo", FileDialog.LOAD);
        dialogo.setVisible(true);
        if (dialogo.getFile() != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Archivo seleccionado:\n" + dialogo.getDirectory() + dialogo.getFile(),
                    "Abrir",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void guardarArchivoNativo() {
        FileDialog dialogo = new FileDialog(this, "Guardar archivo", FileDialog.SAVE);
        dialogo.setFile("reserva.txt");
        dialogo.setVisible(true);
        if (dialogo.getFile() != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Archivo de destino seleccionado:\n" + dialogo.getDirectory() + dialogo.getFile(),
                    "Guardar",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == itemAbrir) {
            abrirArchivoNativo();
        } else if (origen == itemGuardar) {
            guardarArchivoNativo();
        } else if (origen == itemSalir) {
            int resp = JOptionPane.showConfirmDialog(
                    this,
                    "¿Desea salir de la aplicación?",
                    "Confirmar salida",
                    JOptionPane.YES_NO_OPTION
            );
            if (resp == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        } else if (origen == itemAlta || origen == botonAlta) {
            new VentanaAltaReserva(this, true, iconoVentana);
        } else if (origen == itemBaja || origen == botonBaja) {
            JOptionPane.showMessageDialog(
                    this,
                    "La opción 'Baja Reservas' aún no está desarrollada.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else if (origen == itemAcerca) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gestión Hotel Gran Huércal de Almería\nAutor: Alberto Fernández Mateo",
                    "Acerca de...",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}