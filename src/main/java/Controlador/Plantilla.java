/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Gemit
 */
public final class Plantilla {

    @FunctionalInterface
    public interface Mapeador<T> {
        T mapear(ResultSet rs) throws SQLException;
    }

    private Plantilla() { }

    public static <T> List<T> consultar(String sql, Mapeador<T> mapeador, Object... params) throws SQLException {
        try (Connection con = ConexionBD.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            asignar(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                List<T> lista = new ArrayList<>();
                while (rs.next()) {
                    lista.add(mapeador.mapear(rs));
                }
                return lista;
            }
        }
    }

    /** Devuelve el primer resultado o null si no hay. */
    public static <T> T consultarUno(String sql, Mapeador<T> mapeador, Object... params) throws SQLException {
        List<T> lista = consultar(sql, mapeador, params);
        return lista.isEmpty() ? null : lista.get(0);
    }

    /** INSERT / UPDATE / DELETE (con COMMIT automático). */
    public static int actualizar(String sql, Object... params) throws SQLException {
        try (Connection con = ConexionBD.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            asignar(ps, params);
            return ps.executeUpdate();
        }
    }

    /** Asigna los parámetros ya dentro de una conexión (para transacciones manuales). */
    static void asignar(PreparedStatement ps, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            Object p = params[i];
            int pos = i + 1;
            if (p == null) {
                ps.setNull(pos, Types.NULL);
            } else if (p instanceof LocalDate d) {
                ps.setDate(pos, java.sql.Date.valueOf(d));
            } else if (p instanceof LocalDateTime dt) {
                ps.setTimestamp(pos, Timestamp.valueOf(dt));
            } else {
                ps.setObject(pos, p);
            }
        }
    }
}
