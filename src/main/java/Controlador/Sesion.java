/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author Gemit
 */
public final class Sesion {

    private static String usuario;
    private static String rol;

    private Sesion() { }

    public static void iniciar(String nombreUsuario, String rolUsuario) {
        usuario = nombreUsuario;
        rol = rolUsuario;
    }

    public static void cerrar() {
        usuario = null;
        rol = null;
    }

    public static String getUsuario() {
        return usuario;
    }

    public static String getRol() {
        return rol;
    }

    public static boolean esAdmin() {
        return "ADMIN".equals(rol);
    }
}
