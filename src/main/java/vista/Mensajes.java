/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 *
 * @author Gemit
 */
public final class Mensajes {

    private Mensajes() { }

    public static void aviso(Component padre, String mensaje) {
        JOptionPane.showMessageDialog(padre, mensaje, "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirmar(Component padre, String mensaje) {
        return JOptionPane.showConfirmDialog(padre, mensaje, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    /** Muestra el error de Oracle en lenguaje entendible. */
    public static void error(Component padre, Exception e) {
        JOptionPane.showMessageDialog(padre, traducir(e), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static String traducir(Exception e) {
        String m = (e.getMessage() == null) ? e.toString() : e.getMessage();
        // Errores que lanzan nuestros procedimientos con RAISE_APPLICATION_ERROR (ORA-20001...)
        java.util.regex.Matcher propio = java.util.regex.Pattern.compile("ORA-20\\d{3}: ([^\\n]*)").matcher(m);
        if (propio.find()) {
            return propio.group(1).trim();
        }
        if (m.contains("ORA-02292")) {
            return "No se puede eliminar: hay registros relacionados (copias, alquileres, etc.).";
        }
        if (m.contains("ORA-02291")) {
            return "Falta un dato relacionado (por ejemplo, la sucursal indicada no existe).";
        }
        if (m.contains("ORA-12899")) {
            return "Alguno de los textos es demasiado largo para su campo.";
        }
        if (m.contains("ORA-01400")) {
            return "Falta un dato obligatorio.";
        }
        if (m.contains("ORA-00001")) {
            return "Ese registro ya existe.";
        }
        if (m.contains("ORA-02290")) {
            return "Alguno de los valores no cumple las reglas de la base de datos.";
        }
        // Solo la primera línea (Oracle agrega líneas técnicas extra)
        int salto = m.indexOf('\n');
        return salto > 0 ? m.substring(0, salto) : m;
    }
}
