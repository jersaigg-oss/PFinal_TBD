/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Sucursal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class SucursalDAO implements CrudDAO<Sucursal, Integer> {

    private static Sucursal mapear(ResultSet rs) throws SQLException {
        return new Sucursal(rs.getInt("idSucursal"), rs.getString("calle"),
                rs.getString("telefono"), rs.getString("codigo_postal"));
    }

    @Override
    public void alta(Sucursal s) throws SQLException {
        Plantilla.actualizar("INSERT INTO Sucursal (calle, telefono, codigo_postal) VALUES (?, ?, ?)",
                s.calle(), s.telefono(), s.codigoPostal());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Sucursal WHERE idSucursal = ?", id);
    }

    @Override
    public void cambio(Sucursal s) throws SQLException {
        Plantilla.actualizar("UPDATE Sucursal SET calle = ?, telefono = ?, codigo_postal = ? WHERE idSucursal = ?",
                s.calle(), s.telefono(), s.codigoPostal(), s.id());
    }

    @Override
    public Sucursal consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Sucursal WHERE idSucursal = ?", SucursalDAO::mapear, id);
    }

    @Override
    public List<Sucursal> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Sucursal ORDER BY idSucursal", SucursalDAO::mapear);
    }
}
