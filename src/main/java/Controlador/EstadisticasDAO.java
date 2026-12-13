/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Gemit
 */
public class EstadisticasDAO {

    private static Map<String, Number> aMapa(List<Map.Entry<String, Number>> filas) {
        Map<String, Number> mapa = new LinkedHashMap<>();
        for (Map.Entry<String, Number> f : filas) {
            mapa.put(f.getKey(), f.getValue());
        }
        return mapa;
    }

    public Map<String, Number> alquileresPorCategoria() throws SQLException {
        return aMapa(Plantilla.consultar(
                "SELECT categoria, COUNT(*) FROM v_alquileres_detalle GROUP BY categoria ORDER BY 2 DESC",
                rs -> Map.entry(rs.getString(1), (Number) rs.getInt(2))));
    }

    public Map<String, Number> copiasPorEstado() throws SQLException {
        return aMapa(Plantilla.consultar(
                "SELECT estado, COUNT(*) FROM Copia_Pelicula GROUP BY estado ORDER BY estado",
                rs -> Map.entry(rs.getString(1), (Number) rs.getInt(2))));
    }

    public Map<String, Number> ingresosPorSucursal() throws SQLException {
        return aMapa(Plantilla.consultar(
                "SELECT sucursal, SUM(costo) FROM v_alquileres_detalle GROUP BY sucursal ORDER BY sucursal",
                rs -> Map.entry(rs.getString(1), (Number) rs.getDouble(2))));
    }

    /** Filas (todas como texto) para un reporte. */
    public List<Map<String, ?>> detalleAlquileres() throws SQLException {
        return Plantilla.consultar(
                "SELECT id_alquiler, cliente, titulo, sucursal, situacion, "
                        + "TO_CHAR(fecha_alquiler, 'YYYY-MM-DD HH24:MI') AS fecha_alquiler, "
                        + "TO_CHAR(costo, 'FM999990.00') AS costo "
                        + "FROM v_alquileres_detalle ORDER BY id_alquiler",
                rs -> {
                    Map<String, Object> fila = new LinkedHashMap<>();
                    fila.put("id_alquiler", rs.getString("id_alquiler"));
                    fila.put("cliente", rs.getString("cliente"));
                    fila.put("titulo", rs.getString("titulo"));
                    fila.put("sucursal", rs.getString("sucursal"));
                    fila.put("situacion", rs.getString("situacion"));
                    fila.put("fecha_alquiler", rs.getString("fecha_alquiler"));
                    fila.put("costo", rs.getString("costo"));
                    return fila;
                });
    }
}
