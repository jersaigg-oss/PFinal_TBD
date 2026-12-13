/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import java.sql.SQLException;
import java.util.Optional;

/**
 *
 * @author Gemit
 */
public class UsuarioDAO {

    /** @return el rol (ADMIN / CAJERO) si las credenciales son correctas, vacío si no. */
    public Optional<String> autenticar(String usuario, String clave) throws SQLException {
        String rol = Plantilla.consultarUno("SELECT fn_autenticar(?, ?) FROM dual",
                rs -> rs.getString(1), usuario, clave);
        return Optional.ofNullable(rol);
    }
}
