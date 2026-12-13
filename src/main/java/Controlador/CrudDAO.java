/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controlador;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public interface CrudDAO<T, K> {

    void alta(T entidad) throws SQLException;

    void baja(K id) throws SQLException;

    void cambio(T entidad) throws SQLException;

    T consulta(K id) throws SQLException;

    List<T> consultaTodos() throws SQLException;
}
