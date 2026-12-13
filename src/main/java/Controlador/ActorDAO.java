/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Actor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class ActorDAO implements CrudDAO<Actor, Integer> {

    private static Actor mapear(ResultSet rs) throws SQLException {
        return new Actor(rs.getInt("idActor"), rs.getString("nombreActor"));
    }

    @Override
    public void alta(Actor a) throws SQLException {
        Plantilla.actualizar("INSERT INTO Actor (nombreActor) VALUES (?)", a.nombre());
    }

    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Pelicula_Actor WHERE idActor = ?", id);
        Plantilla.actualizar("DELETE FROM Actor WHERE idActor = ?", id);
    }

    @Override
    public void cambio(Actor a) throws SQLException {
        Plantilla.actualizar("UPDATE Actor SET nombreActor = ? WHERE idActor = ?", a.nombre(), a.id());
    }

    @Override
    public Actor consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Actor WHERE idActor = ?", ActorDAO::mapear, id);
    }

    @Override
    public List<Actor> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Actor ORDER BY idActor", ActorDAO::mapear);
    }
}