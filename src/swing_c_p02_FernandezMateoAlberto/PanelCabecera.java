package swing_c_p02_FernandezMateoAlberto;

import javax.swing.*;
import java.awt.*;

/**
 * Panel 1: Cabecera con el nombre del hotel.
 */
public class PanelCabecera extends JPanel {
    private JLabel lblNombreHotel;

    public PanelCabecera(String nombreHotel) {
        this.setLayout(new BorderLayout());

        // Color de fondo diferenciado (azul oscuro)
        this.setBackground(new Color(0, 51, 102));
        // Borde: línea dorada de 3 píxeles
        this.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 3));
        this.setPreferredSize(new Dimension(0, 80));

        lblNombreHotel = new JLabel(nombreHotel, SwingConstants.CENTER);
        // Fuente: tipo, estilo (negrita) y tamaño
        lblNombreHotel.setFont(new Font("Serif", Font.BOLD, 36));
        // Blanco sobre azul oscuro: buen contraste
        lblNombreHotel.setForeground(Color.WHITE);

        this.add(lblNombreHotel, BorderLayout.CENTER);
    }
}
