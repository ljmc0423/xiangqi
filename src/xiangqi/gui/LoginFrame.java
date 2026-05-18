/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.logic.GestorJugadores;
import javax.swing.*;
import java.awt.*;

/**
 * Ventana de Login — solo inicia sesión.
 * Regresa al StartMenuFrame si el usuario cancela.
 */
/**
 *
 * @author ljmc2
 */
public class LoginFrame extends JFrame {

    private final IGestorDatos  dataManager;
    private final GestorJugadores playerManager;
    private final StartMenuFrame startMenu;

    private JTextField     txtUsername;
    private JPasswordField txtPassword;
    private JLabel         lblMessage;

    public LoginFrame(IGestorDatos dataManager, GestorJugadores playerManager,
                      StartMenuFrame startMenu) {
        this.dataManager   = dataManager;
        this.playerManager = playerManager;
        this.startMenu     = startMenu;
        buildUI();
    }

    private void buildUI() {
        setTitle("Xiangqi — Iniciar Sesión");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { doCancel(); }
        });
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        main.setBackground(new Color(245, 235, 210));

        JLabel title = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(new Color(150, 20, 20));
        main.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 12));
        form.setOpaque(false);

        form.add(makeLabel("Usuario:"));
        txtUsername = new JTextField();
        form.add(txtUsername);

        form.add(makeLabel("Password:"));
        txtPassword = new JPasswordField();
        form.add(txtPassword);

        JButton btnLogin  = makeButton("Iniciar Sesión", new Color(150, 20, 20));
        JButton btnCancel = makeButton("Cancelar",       new Color(80, 80, 80));

        btnLogin.addActionListener(e  -> doLogin());
        btnCancel.addActionListener(e -> doCancel());

        form.add(btnLogin);
        form.add(btnCancel);

        main.add(form, BorderLayout.CENTER);

        lblMessage = new JLabel(" ", SwingConstants.CENTER);
        lblMessage.setForeground(new Color(150, 20, 20));
        lblMessage.setFont(new Font("SansSerif", Font.PLAIN, 12));
        main.add(lblMessage, BorderLayout.SOUTH);

        add(main);
    }

    private void doLogin() {
        try {
            String user = txtUsername.getText().trim();
            String pass = new String(txtPassword.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                lblMessage.setText("Por favor ingrese usuario y password.");
                return;
            }

            boolean ok = playerManager.iniciarSesion(user, pass);
            if (ok) {
                startMenu.dispose();
                MainMenuFrame menu = new MainMenuFrame(dataManager, playerManager);
                menu.setVisible(true);
                this.dispose();
            } else {
                lblMessage.setText("Usuario o password incorrecto.");
                txtPassword.setText("");
            }
        } catch (Exception e) {
            lblMessage.setText("Error al iniciar sesión.");
        }
    }

    private void doCancel() {
        this.dispose();
        startMenu.setVisible(true);
    }

    private JLabel makeLabel(String text) {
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
