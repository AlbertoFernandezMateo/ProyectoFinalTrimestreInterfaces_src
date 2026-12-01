package swing_c_p02_FernandezMateoAlberto;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelCabecera extends JPanel {

    public PanelCabecera(String titulo) {
        this.setLayout(new BorderLayout());
        this.setBackground(new Color(0, 51, 102));
        this.setPreferredSize(new Dimension(0, 62));
        this.setBorder(BorderFactory.createLineBorder(new Color(230, 195, 55), 3));

        JLabel etiquetaTitulo = new JLabel(titulo, JLabel.CENTER);
        etiquetaTitulo.setFont(new Font("Serif", Font.BOLD, 30));
        etiquetaTitulo.setForeground(Color.WHITE);

        this.add(etiquetaTitulo, BorderLayout.CENTER);
    }
}