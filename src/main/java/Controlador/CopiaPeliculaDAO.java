/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.CopiaPelicula;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class CopiaPeliculaDAO implements CrudDAO<CopiaPelicula, Integer> {

    private static CopiaPelicula mapear(ResultSet rs) throws SQLException {
        return new CopiaPelicula(rs.getInt("idPelicula"), rs.getString("estado"),
                rs.getInt("idCatalogo"), rs.getInt("idSucursal"));
    }

    @Override
    public void alta(CopiaPelicula c) throws SQLException {
        Plantilla.actualizar("INSERT INTO Copia_Pelicula (estado, idCatalogo, idSucursal) VALUES (?, ?, ?)",
                c.estado(), c.idCatalogo(), c.idSucursal());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Copia_Pelicula WHERE idPelicula = ?", id);
    }

    @Override
    public void cambio(CopiaPelicula c) throws SQLException {
        Plantilla.actualizar("UPDATE Copia_Pelicula SET estado = ?, idCatalogo = ?, idSucursal = ? WHERE idPelicula = ?",
                c.estado(), c.idCatalogo(), c.idSucursal(), c.id());
    }

    @Override
    public CopiaPelicula consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Copia_Pelicula WHERE idPelicula = ?",
                CopiaPeliculaDAO::mapear, id);
    }

    @Override
    public List<CopiaPelicula> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Copia_Pelicula ORDER BY idPelicula", CopiaPeliculaDAO::mapear);
    }
}
