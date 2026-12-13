/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Controlador.DAOFactory;
import Controlador.Sesion;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 *
 * @author Gemit
 */
public class VentanaLogin extends JFrame {

    private final JTextField txtUsuario = new JTextField(16);
    private final JPasswordField txtClave = new JPasswordField(16);

    public VentanaLogin() {
        super("Videos S.A. - Iniciar sesión");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Videos S.A.", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 24f));
        JLabel subtitulo = new JLabel("Inicia sesión para continuar", SwingConstants.CENTER);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setLabelFor(txtUsuario);
        lblUsuario.setDisplayedMnemonic('U');
        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setLabelFor(txtClave);
        lblClave.setDisplayedMnemonic('C');

        JButton btnIngresar = new JButton("Ingresar");
        JButton btnSalir = new JButton("Salir");
        btnIngresar.addActionListener(e -> ingresar());
        btnSalir.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnIngresar);   // Enter = Ingresar

        JPanel botones = new JPanel(new java.awt.GridLayout(1, 2, 10, 0));
        botones.add(btnIngresar);
        botones.add(btnSalir);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(titulo, g);
        g.gridy = 1;
        panel.add(subtitulo, g);
        g.gridy = 2; g.gridwidth = 1; g.weightx = 0;
        panel.add(lblUsuario, g);
        g.gridx = 1; g.weightx = 1;
        panel.add(txtUsuario, g);
        g.gridx = 0; g.gridy = 3; g.weightx = 0;
        panel.add(lblClave, g);
        g.gridx = 1; g.weightx = 1;
        panel.add(txtClave, g);
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; g.insets = new Insets(14, 5, 5, 5);
        panel.add(botones, g);

        setContentPane(panel);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        char[] clave = txtClave.getPassword();
        try {
            if (usuario.isEmpty() || clave.length == 0) {
                Mensajes.aviso(this, "Escribe tu usuario y tu contraseña.");
                return;
            }
            Optional<String> rol = DAOFactory.usuarios().autenticar(usuario, new String(clave));
            if (rol.isEmpty()) {
                Mensajes.aviso(this, "Usuario o contraseña incorrectos.");
                txtClave.setText("");
                txtClave.requestFocusInWindow();
                return;
            }
            Sesion.iniciar(usuario, rol.get());
            dispose();
            new VistaIni().setVisible(true);
        } catch (SQLException ex) {
            Mensajes.error(this, ex);
        } finally {
            Arrays.fill(clave, '\0');   // no dejar la contraseña en memoria
        }
    }
}
