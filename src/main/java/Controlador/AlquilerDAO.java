/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Conexion.ConexionBD;
import Modelo.Alquiler;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class AlquilerDAO implements CrudDAO<Alquiler, Integer> {

    private static Alquiler mapear(ResultSet rs) throws SQLException {
        Timestamp dev = rs.getTimestamp("fecha_Devolucion");
        return new Alquiler(rs.getInt("idAlquiler"), rs.getTimestamp("fecha_Alquiler").toLocalDateTime(),
                dev == null ? null : dev.toLocalDateTime(), rs.getInt("idCliente"), rs.getInt("idPelicula"));
    }

    // Registra un alquiler y devuelve el id del nuevo alquiler. 
    public int registrar(int idCliente, int idPelicula) throws SQLException {
        try (Connection con = ConexionBD.getInstance().getConnection();
             CallableStatement cs = con.prepareCall("{call sp_registrar_alquiler(?, ?, ?)}")) {
            cs.setInt(1, idCliente);
            cs.setInt(2, idPelicula);
            cs.registerOutParameter(3, Types.NUMERIC);
            cs.execute();
            return cs.getInt(3);
        }
    }

    // Registra la devolución (procedimiento almacenado) y devuelve el total a cobrar. 
    public BigDecimal devolver(int idAlquiler) throws SQLException {
        try (Connection con = ConexionBD.getInstance().getConnection();
             CallableStatement cs = con.prepareCall("{call sp_registrar_devolucion(?, ?)}")) {
            cs.setInt(1, idAlquiler);
            cs.registerOutParameter(2, Types.NUMERIC);
            cs.execute();
            return cs.getBigDecimal(2);
        }
    }

    /**
     * Listado para la pantalla: sale de la vista v_alquileres_detalle.
     * Columnas: id, cliente, película, copia, fecha alquiler, fecha devolución, costo.
     */
    public List<Object[]> listarDetalle() throws SQLException {
        return Plantilla.consultar(
                "SELECT id_alquiler, cliente, titulo, id_copia, "
                        + "TO_CHAR(fecha_alquiler, 'DD/MM/YYYY HH24:MI'), "
                        + "TO_CHAR(fecha_devolucion, 'DD/MM/YYYY HH24:MI'), costo "
                        + "FROM v_alquileres_detalle ORDER BY id_alquiler DESC",
                rs -> new Object[] {rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4),
                    rs.getString(5), rs.getString(6) == null ? "" : rs.getString(6), rs.getBigDecimal(7)});
    }

    @Override
    public void alta(Alquiler a) throws SQLException {
        registrar(a.idCliente(), a.idPelicula());
    }

    /** El trigger libera la copia si el alquiler seguía abierto. */
    @Override
    public void baja(Integer id) throws SQLException {
        Plantilla.actualizar("DELETE FROM Alquiler WHERE idAlquiler = ?", id);
    }

    /** Solo se puede modificar la fecha de devolución (el trigger ajusta el estado de la copia). */
    @Override
    public void cambio(Alquiler a) throws SQLException {
        Plantilla.actualizar("UPDATE Alquiler SET fecha_Devolucion = ? WHERE idAlquiler = ?",
                a.fechaDevolucion(), a.id());
    }

    @Override
    public Alquiler consulta(Integer id) throws SQLException {
        return Plantilla.consultarUno("SELECT * FROM Alquiler WHERE idAlquiler = ?", AlquilerDAO::mapear, id);
    }

    @Override
    public List<Alquiler> consultaTodos() throws SQLException {
        return Plantilla.consultar("SELECT * FROM Alquiler ORDER BY idAlquiler", AlquilerDAO::mapear);
    }
}
