/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.logic.GestorJugadores;
import xiangqi.model.Jugador;
import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author ljmc2
 */
public class AccountFrame extends JFrame {

    private final IGestorDatos  dataManager;
    private final GestorJugadores playerManager;
    private final MainMenuFrame parent;

    public AccountFrame(IGestorDatos dataManager, GestorJugadores playerManager,
                        MainMenuFrame parent) {
        this.dataManager   = dataManager;
        this.playerManager = playerManager;
        this.parent        = parent;
        buildUI();
    }

    private void buildUI() {
        Jugador me = playerManager.getJugadorConSesion();
        setTitle("Mi Cuenta — " + me.getNombreUsuario());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 380);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        main.setBackground(new Color(245, 235, 210));

        // Título
        JLabel title = new JLabel("Mi Cuenta", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(new Color(150, 20, 20));
        main.add(title, BorderLayout.NORTH);

        // Info del usuario
        JPanel info = new JPanel(new GridLayout(4, 2, 8, 8));
        info.setOpaque(false);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        info.add(bold("Usuario:"));       info.add(new JLabel(me.getNombreUsuario()));
        info.add(bold("Puntos:"));        info.add(new JLabel(String.valueOf(me.getPuntos())));
        info.add(bold("Miembro desde:")); info.add(new JLabel(me.getFechaRegistro().format(fmt)));
        info.add(bold("Estado:"));        info.add(new JLabel(me.estaActivo() ? "Activo" : "Inactivo"));

        main.add(info, BorderLayout.CENTER);

        // Botones
        JPanel buttons = new JPanel(new GridLayout(3, 1, 0, 10));
        buttons.setOpaque(false);

        JButton btnChangePass = makeButton("🔑  Cambiar Password", new Color(60, 80, 140));
        JButton btnDelete     = makeButton("🗑  Eliminar Mi Cuenta", new Color(150, 20, 20));
        JButton btnBack       = makeButton("← Volver",              new Color(80, 80, 80));

        btnChangePass.addActionListener(e -> doChangePassword());
        btnDelete.addActionListener(e     -> doDeleteAccount());
        btnBack.addActionListener(e       -> this.dispose());

        buttons.add(btnChangePass);
        buttons.add(btnDelete);
        buttons.add(btnBack);

        main.add(buttons, BorderLayout.SOUTH);
        add(main);
    }

    // -------------------------------------------------------------------------
    // Acciones
    // -------------------------------------------------------------------------

    private void doChangePassword() {
        try {
            JPasswordField txtCurrent = new JPasswordField();
            JPasswordField txtNew     = new JPasswordField();
            JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));
            panel.add(new JLabel("Password actual:"));  panel.add(txtCurrent);
            panel.add(new JLabel("Nuevo password (5 caracteres alfanuméricos):"));
            panel.add(txtNew);

            int result = JOptionPane.showConfirmDialog(this, panel,
                    "Cambiar Password", JOptionPane.OK_CANCEL_OPTION);
            if (result != JOptionPane.OK_OPTION) return;

            String current = new String(txtCurrent.getPassword());
            String newPass = new String(txtNew.getPassword());

            GestorJugadores.ResultadoCambioContrasena res =
                    playerManager.cambiarContrasena(current, newPass);

            switch (res) {
                case EXITOSO:
                    JOptionPane.showMessageDialog(this, "Password cambiado exitosamente.");
                    break;
                case CONTRASENA_ACTUAL_INCORRECTA:
                    JOptionPane.showMessageDialog(this, "El password actual es incorrecto.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    break;
                case CONTRASENA_NUEVA_INVALIDA:
                    JOptionPane.showMessageDialog(this,
                            "El nuevo password debe tener exactamente 5 caracteres alfanuméricos.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Error al cambiar password.",
                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) { /* nunca tronar */ }
    }

    private void doDeleteAccount() {
        try {
            JPasswordField txtPass = new JPasswordField();
            JPanel panel = new JPanel(new BorderLayout(5, 5));
            panel.add(new JLabel("Ingresa tu password para confirmar:"), BorderLayout.NORTH);
            panel.add(txtPass, BorderLayout.CENTER);

            int result = JOptionPane.showConfirmDialog(this, panel,
                    "Eliminar Cuenta", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return;

            String pass = new String(txtPass.getPassword());
            GestorJugadores.ResultadoEliminacion res = playerManager.eliminarCuenta(pass);

            switch (res) {
                case EXITOSO:
                    JOptionPane.showMessageDialog(this, "Cuenta eliminada.");
                    this.dispose();
                    parent.dispose();
                    StartMenuFrame start = new StartMenuFrame(dataManager);
                    start.setVisible(true);
                    break;
                case CONTRASENA_INCORRECTA:
                    JOptionPane.showMessageDialog(this, "Password incorrecto.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Error al eliminar cuenta.",
                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) { /* nunca tronar */ }
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private JLabel bold(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        return l;
    }

    private JButton makeButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        return btn;
    }
}
