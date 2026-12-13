/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Opcion;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class CatalogoDAO {

    public List<Opcion> codigosPostales() throws SQLException {
        return Plantilla.consultar(
                "SELECT codigo_postal, ciudad, estado FROM CodigoPostal ORDER BY codigo_postal",
                rs -> new Opcion(rs.getString(1), rs.getString(1) + " - " + rs.getString(2) + ", " + rs.getString(3)));
    }

    public List<Opcion> sucursales() throws SQLException {
        return Plantilla.consultar(
                "SELECT s.idSucursal, s.calle, cp.ciudad FROM Sucursal s "
                        + "JOIN CodigoPostal cp ON cp.codigo_postal = s.codigo_postal ORDER BY s.idSucursal",
                rs -> new Opcion(rs.getInt(1), rs.getInt(1) + " - " + rs.getString(2) + " (" + rs.getString(3) + ")"));
    }

    public List<Opcion> categoriasEmpleado() throws SQLException {
        return Plantilla.consultar(
                "SELECT idCategoria, nombreCateg FROM Categoria_Empl ORDER BY nombreCateg",
                rs -> new Opcion(rs.getInt(1), rs.getString(2)));
    }

    public List<Opcion> clientes() throws SQLException {
        return Plantilla.consultar(
                "SELECT idCliente, nombre, apellido FROM Cliente ORDER BY nombre, apellido",
                rs -> new Opcion(rs.getInt(1), rs.getInt(1) + " - " + rs.getString(2) + " " + rs.getString(3)));
    }

    public List<Opcion> peliculas() throws SQLException {
        return Plantilla.consultar(
                "SELECT idCatalogo, titulo FROM Pelicula ORDER BY titulo",
                rs -> new Opcion(rs.getInt(1), rs.getString(2)));
    }

    public List<Opcion> actores() throws SQLException {
        return Plantilla.consultar(
                "SELECT idActor, nombreActor FROM Actor ORDER BY nombreActor",
                rs -> new Opcion(rs.getInt(1), rs.getString(2)));
    }

    /** Todas las copias, con su estado en el texto, para el formulario de alquileres. */
    public List<Opcion> copias() throws SQLException {
        return Plantilla.consultar(
                "SELECT c.idPelicula, p.titulo, c.estado, s.calle FROM Copia_Pelicula c "
                        + "JOIN Pelicula p ON p.idCatalogo = c.idCatalogo "
                        + "JOIN Sucursal s ON s.idSucursal = c.idSucursal ORDER BY p.titulo, c.idPelicula",
                rs -> new Opcion(rs.getInt(1), "#" + rs.getInt(1) + " " + rs.getString(2)
                        + " [" + rs.getString(3) + "] - " + rs.getString(4)));
    }

    public List<Opcion> copiasDisponibles() throws SQLException {
        return Plantilla.consultar(
                "SELECT c.idPelicula, p.titulo, s.calle FROM Copia_Pelicula c "
                        + "JOIN Pelicula p ON p.idCatalogo = c.idCatalogo "
                        + "JOIN Sucursal s ON s.idSucursal = c.idSucursal "
                        + "WHERE LOWER(c.estado) = 'disponible' ORDER BY p.titulo, c.idPelicula",
                rs -> new Opcion(rs.getInt(1), "#" + rs.getInt(1) + " " + rs.getString(2) + " - " + rs.getString(3)));
    }
}
