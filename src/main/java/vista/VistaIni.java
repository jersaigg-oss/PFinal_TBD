/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Controlador.Sesion;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 *
 * @author Gemit
 */
public class VistaIni extends JFrame {

    private Ventana_Cliente clientes;
    private Ventana_Peliculas peliculas;
    private Ventana_Alquileres alquileres;

    public VistaIni() {
        super("Videos S.A. - Alquiler de películas");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Videos S.A.", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 26f));
        JLabel quien = new JLabel("Usuario: " + Sesion.getUsuario() + " (" + Sesion.getRol() + ")",
                SwingConstants.CENTER);
        JLabel subtitulo = new JLabel("¿Qué quieres administrar?", SwingConstants.CENTER);

        JPanel encabezado = new JPanel(new GridLayout(0, 1, 0, 4));
        encabezado.add(titulo);
        encabezado.add(quien);
        encabezado.add(subtitulo);

        JButton btnClientes = boton("Clientes");
        JButton btnPeliculas = boton("Películas");
        JButton btnAlquileres = boton("Alquileres");
        JButton btnSesion = boton("Cerrar sesión");
        JButton btnSalir = boton("Salir");

        btnClientes.addActionListener(e -> abrirClientes());
        btnPeliculas.addActionListener(e -> abrirPeliculas());
        btnAlquileres.addActionListener(e -> abrirAlquileres());
        btnSesion.addActionListener(e -> cerrarSesion());
        btnSalir.addActionListener(e -> System.exit(0));

        if (!Sesion.esAdmin()) {
            btnPeliculas.setEnabled(false);
            btnPeliculas.setToolTipText("Solo los administradores pueden administrar el catálogo.");
        }

        JPanel botones = new JPanel(new GridLayout(0, 1, 0, 10));
        botones.add(btnClientes);
        botones.add(btnPeliculas);
        botones.add(btnAlquileres);
        botones.add(btnSesion);
        botones.add(btnSalir);

        JPanel contenido = new JPanel(new BorderLayout(0, 18));
        contenido.setBorder(BorderFactory.createEmptyBorder(24, 40, 24, 40));
        contenido.add(encabezado, BorderLayout.NORTH);
        contenido.add(botones, BorderLayout.CENTER);

        setContentPane(contenido);
        pack();
        setMinimumSize(new Dimension(360, getHeight()));
        setLocationRelativeTo(null);
    }

    private static JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setFont(b.getFont().deriveFont(15f));
        b.setPreferredSize(new Dimension(260, 42));
        return b;
    }

    private void abrirClientes() {
        if (clientes == null || !clientes.isDisplayable()) {
            clientes = new Ventana_Cliente();
        }
        mostrar(clientes);
    }

    private void abrirPeliculas() {
        if (peliculas == null || !peliculas.isDisplayable()) {
            peliculas = new Ventana_Peliculas();
        }
        mostrar(peliculas);
    }

    private void abrirAlquileres() {
        if (alquileres == null || !alquileres.isDisplayable()) {
            alquileres = new Ventana_Alquileres();
        }
        mostrar(alquileres);
    }

    private static void mostrar(JFrame ventana) {
        ventana.setVisible(true);
        ventana.setState(JFrame.NORMAL);
        ventana.toFront();
    }

    /** Cierra las pantallas abiertas, borra la sesión y vuelve al login. */
    private void cerrarSesion() {
        for (JFrame f : new JFrame[] {clientes, peliculas, alquileres}) {
            if (f != null) {
                f.dispose();
            }
        }
        Sesion.cerrar();
        dispose();
        new VentanaLogin().setVisible(true);
    }
}
