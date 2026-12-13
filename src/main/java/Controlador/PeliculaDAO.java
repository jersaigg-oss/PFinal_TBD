/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Opcion;
import Modelo.Pelicula;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class PeliculaDAO implements CrudDAO<Pelicula, Integer> {

    private static Pelicula mapear(ResultSet rs) throws SQLException {
        return new Pelicula(rs.getInt("idCatalogo"), rs.getString("titulo"), rs.getString("categoria"),
                rs.getBigDecimal("alq_diario"), rs.getString("director"), rs.getBigDecimal("coste"));
    }

    @Override
    public void alta(Pelicula p) throws SQLException {
        Plantilla.actualizar("INSERT INTO Pelicula (titulo, categoria, alq_diario, director, coste) VALUES (?, ?, ?, ?, ?)",
                p.titulo(), p.categoria(), p.alquilerDiario(), p.director(), p.coste());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        // Primero el reparto (tabla intermedia), luego la película.
        // Si la película tiene copias, Oracle rechaza el borrado (ORA-02292).
        Plantilla.actualizar("DELETE FROM Pelicula_Actor WHERE idCatalogo = ?", id);
        Plantilla.actualizar("DELETE FROM Pelicula WHERE idCatalogo = ?", id);
    }

    @Override
    public void cambio(Pelicula p) throws SQLException {
        Plantilla.actualizar("UPDATE Pelicula SET titulo = ?, categoria = ?, alq_diario = ?, director = ?, coste = ? WHERE idCatalogo = ?",
                p.titulo(), p.categoria(), p.alquilerDiario(), p.director(), p.coste(), p.id());
    }

    @Override
    public Pelicula consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Pelicula WHERE idCatalogo = ?", PeliculaDAO::mapear, id);
    }

    @Override
    public List<Pelicula> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Pelicula ORDER BY idCatalogo", PeliculaDAO::mapear);
    }

    // ---- Reparto (relación muchos a muchos Pelicula_Actor) ----

    public List<Opcion> actoresDe(int idCatalogo) throws SQLException {
        return Plantilla.consultar(
                "SELECT a.idActor, a.nombreActor FROM Actor a "
                        + "JOIN Pelicula_Actor pa ON pa.idActor = a.idActor "
                        + "WHERE pa.idCatalogo = ? ORDER BY a.nombreActor",
                rs -> new Opcion(rs.getInt(1), rs.getString(2)), idCatalogo);
    }

    public void asignarActor(int idCatalogo, int idActor) throws SQLException {
        Plantilla.actualizar("INSERT INTO Pelicula_Actor (idCatalogo, idActor) VALUES (?, ?)", idCatalogo, idActor);
    }

    public void quitarActor(int idCatalogo, int idActor) throws SQLException {
        Plantilla.actualizar("DELETE FROM Pelicula_Actor WHERE idCatalogo = ? AND idActor = ?", idCatalogo, idActor);
    }
}

