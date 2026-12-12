/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Gemit
 */
public class ConexionBD {
    
     private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    private static final String USUARIO = "admin";
    private static final String CLAVE = "admin123";

    private static final ConexionBD INSTANCIA = new ConexionBD();

    private ConexionBD() { }

    public static ConexionBD getInstance() {
        return INSTANCIA;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    // Compatibilidad con el código anterior (ConexionBD.get()).
    public static Connection get() throws SQLException {
        return INSTANCIA.getConnection();
    }
    
    
}
