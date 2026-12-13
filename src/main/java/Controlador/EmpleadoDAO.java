/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Empleado;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class EmpleadoDAO implements CrudDAO<Empleado, Integer> {

    private static Empleado mapear(ResultSet rs) throws SQLException {
        return new Empleado(rs.getInt("idEmpleado"), rs.getString("nombre"),
                "S".equals(rs.getString("es_Gerente")), rs.getInt("idSucursal"), rs.getInt("idCategoria"));
    }

    /** En la base se guarda 'S' o 'N' (no true/false). */
    private static String sn(boolean gerente) {
        return gerente ? "S" : "N";
    }

    @Override
    public void alta(Empleado e) throws SQLException {
        Plantilla.actualizar("INSERT INTO Empleado (nombre, es_Gerente, idSucursal, idCategoria) VALUES (?, ?, ?, ?)",
                e.nombre(), sn(e.gerente()), e.idSucursal(), e.idCategoria());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Empleado WHERE idEmpleado = ?", id);
    }

    @Override
    public void cambio(Empleado e) throws SQLException {
        Plantilla.actualizar("UPDATE Empleado SET nombre = ?, es_Gerente = ?, idSucursal = ?, idCategoria = ? WHERE idEmpleado = ?",
                e.nombre(), sn(e.gerente()), e.idSucursal(), e.idCategoria(), e.id());
    }

    @Override
    public Empleado consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Empleado WHERE idEmpleado = ?", EmpleadoDAO::mapear, id);
    }

    @Override
    public List<Empleado> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Empleado ORDER BY idEmpleado", EmpleadoDAO::mapear);
    }
}
