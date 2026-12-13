/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.CategoriaEmpleado;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class CategoriaEmpleadoDAO implements CrudDAO<CategoriaEmpleado, Integer> {

    private static CategoriaEmpleado mapear(ResultSet rs) throws SQLException {
        return new CategoriaEmpleado(rs.getInt("idCategoria"), rs.getString("nombreCateg"),
                rs.getBigDecimal("salarioBase"));
    }

    @Override
    public void alta(CategoriaEmpleado c) throws SQLException {
        Plantilla.actualizar("INSERT INTO Categoria_Empl (nombreCateg, salarioBase) VALUES (?, ?)",
                c.nombre(), c.salarioBase());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Categoria_Empl WHERE idCategoria = ?", id);
    }

    @Override
    public void cambio(CategoriaEmpleado c) throws SQLException {
        Plantilla.actualizar("UPDATE Categoria_Empl SET nombreCateg = ?, salarioBase = ? WHERE idCategoria = ?",
                c.nombre(), c.salarioBase(), c.id());
    }

    @Override
    public CategoriaEmpleado consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Categoria_Empl WHERE idCategoria = ?",
                CategoriaEmpleadoDAO::mapear, id);
    }

    @Override
    public List<CategoriaEmpleado> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Categoria_Empl ORDER BY idCategoria",
                CategoriaEmpleadoDAO::mapear);
    }
}