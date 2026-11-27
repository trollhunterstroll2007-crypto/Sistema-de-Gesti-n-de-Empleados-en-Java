package app;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import view.GestionEmpleadosFrame;

public class Main {

    public static void main(String[] args) {
        // Configuración del tema oscuro para los diálogos de JOptionPane
        UIManager.put("OptionPane.background", new Color(15, 23, 42));
        UIManager.put("Panel.background", new Color(15, 23, 42));
        UIManager.put("OptionPane.messageForeground", new Color(16, 185, 129));
        
        // Ocultar los íconos clásicos de Java para mantener la estética
        UIManager.put("OptionPane.errorIcon", null);
        UIManager.put("OptionPane.informationIcon", null);
        UIManager.put("OptionPane.warningIcon", null);
        UIManager.put("OptionPane.questionIcon", null);
        
        UIManager.put("OptionPane.messageFont", new FontUIResource("Times New Roman", Font.BOLD, 16));
        UIManager.put("OptionPane.buttonFont", new FontUIResource("Times New Roman", Font.BOLD, 15));
        UIManager.put("Button.margin", new Insets(6, 25, 6, 25));
        UIManager.put("Button.background", new Color(15, 23, 42));
        UIManager.put("Button.foreground", new Color(16, 185, 129));
        UIManager.put("Button.border", javax.swing.BorderFactory.createLineBorder(new Color(16, 185, 129), 1, true));
        UIManager.put("Button.focus", new Color(0, 0, 0, 0));

        SwingUtilities.invokeLater(() -> {
            GestionEmpleadosFrame ventana = new GestionEmpleadosFrame();
            ventana.setVisible(true);
        });
    }
}