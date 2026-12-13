/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.CodigoPostal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class CodigoPostalDAO implements CrudDAO<CodigoPostal, String> {

    private static CodigoPostal mapear(ResultSet rs) throws SQLException {
        return new CodigoPostal(rs.getString("codigo_postal"), rs.getString("ciudad"), rs.getString("estado"));
    }

    @Override
    public void alta(CodigoPostal c) throws SQLException {
        Plantilla.actualizar("INSERT INTO CodigoPostal (codigo_postal, ciudad, estado) VALUES (?, ?, ?)",
                c.codigo(), c.ciudad(), c.estado());
    }

    @Override
    public void baja(String codigo) throws SQLException {
        Plantilla.actualizar("DELETE FROM CodigoPostal WHERE codigo_postal = ?", codigo);
    }

    @Override
    public void cambio(CodigoPostal c) throws SQLException {
        Plantilla.actualizar("UPDATE CodigoPostal SET ciudad = ?, estado = ? WHERE codigo_postal = ?",
                c.ciudad(), c.estado(), c.codigo());
    }

    @Override
    public CodigoPostal consulta(String codigo) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM CodigoPostal WHERE codigo_postal = ?",
                CodigoPostalDAO::mapear, codigo);
    }

    @Override
    public List<CodigoPostal> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM CodigoPostal ORDER BY codigo_postal", CodigoPostalDAO::mapear);
    }
}
