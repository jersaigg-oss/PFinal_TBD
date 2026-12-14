/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pfinal_tbdatos;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import vista.VentanaLogin;

/**
 *
 * @author Gemit
 */
public class PFinal_TBDatos {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se queda con el aspecto por defecto
        }

        // Probar la conexión antes de abrir la ventana
        try (Connection c = ConexionBD.getInstance().getConnection()) {
            System.out.println("Conectado a Oracle " + c.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a Oracle:\n" + e.getMessage()
                    + "\n\nRevisa usuario, clave y servicio en Conexion/ConexionBD.java",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}
