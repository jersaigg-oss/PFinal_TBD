/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Actor;
import Modelo.CategoriaEmpleado;
import Modelo.Cliente;
import Modelo.CodigoPostal;
import Modelo.CopiaPelicula;
import Modelo.Empleado;
import Modelo.Sucursal;

/**
 *
 * @author Gemit
 */
public final class DAOFactory {

    private DAOFactory() { }

    public static CrudDAO<Cliente, Integer> clientes() { return new ClienteDAO(); }

    public static CrudDAO<Sucursal, Integer> sucursales() { return new SucursalDAO(); }

    public static CrudDAO<CodigoPostal, String> codigosPostales() { return new CodigoPostalDAO(); }

    public static CrudDAO<CategoriaEmpleado, Integer> categorias() { return new CategoriaEmpleadoDAO(); }

    public static CrudDAO<Empleado, Integer> empleados() { return new EmpleadoDAO(); }

    public static CrudDAO<CopiaPelicula, Integer> copias() { return new CopiaPeliculaDAO(); }

    public static CrudDAO<Actor, Integer> actores() { return new ActorDAO(); }

    // Estos tienen operaciones extra, por eso se devuelve la clase concreta
    public static PeliculaDAO peliculas() { return new PeliculaDAO(); }

    public static AlquilerDAO alquileres() { return new AlquilerDAO(); }

    public static UsuarioDAO usuarios() { return new UsuarioDAO(); }

    public static CatalogoDAO catalogo() { return new CatalogoDAO(); }

    public static EstadisticasDAO estadisticas() { return new EstadisticasDAO(); }
}
