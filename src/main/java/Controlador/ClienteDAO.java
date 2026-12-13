/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class ClienteDAO implements CrudDAO<Cliente, Integer> {

    private static Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(rs.getInt("idCliente"), rs.getString("nombre"), rs.getString("apellido"),
                rs.getString("direccion"), rs.getDate("fecha_Reg").toLocalDate(), rs.getInt("idSucursal"));
    }

    @Override
    public void alta(Cliente c) throws SQLException {
        Plantilla.actualizar("INSERT INTO Cliente (nombre, apellido, direccion, fecha_Reg, idSucursal) VALUES (?, ?, ?, ?, ?)",
                c.nombre(), c.apellido(), c.direccion(), c.fechaRegistro(), c.idSucursal());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Cliente WHERE idCliente = ?", id);
    }

    @Override
    public void cambio(Cliente c) throws SQLException {
        Plantilla.actualizar("UPDATE Cliente SET nombre = ?, apellido = ?, direccion = ?, fecha_Reg = ?, idSucursal = ? WHERE idCliente = ?",
                c.nombre(), c.apellido(), c.direccion(), c.fechaRegistro(), c.idSucursal(), c.id());
    }

    @Override
    public Cliente consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Cliente WHERE idCliente = ?", ClienteDAO::mapear, id);
    }

    @Override
    public List<Cliente> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Cliente ORDER BY idCliente", ClienteDAO::mapear);
    }
}
