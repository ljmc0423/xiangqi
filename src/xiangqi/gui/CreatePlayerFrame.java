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
 * Ventana de Crear Jugador — solo registro de nuevo usuario.
 * Regresa al StartMenuFrame si el usuario cancela.
 */
/**
 *
 * @author ljmc2
 */
public class CreatePlayerFrame extends JFrame {

    private final IGestorDatos   dataManager;
    private final GestorJugadores  playerManager;
    private final StartMenuFrame startMenu;

    private JTextField     txtUsername;
    private JPasswordField txtPassword;
    private JLabel         lblMessage;

    public CreatePlayerFrame(IGestorDatos dataManager, GestorJugadores playerManager,
                             StartMenuFrame startMenu) {
        this.dataManager   = dataManager;
        this.playerManager = playerManager;
        this.startMenu     = startMenu;
        buildUI();
    }

    private void buildUI() {
        setTitle("Xiangqi — Crear Jugador");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { doCancel(); }
        });
        setSize(420, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        main.setBackground(new Color(245, 235, 210));

        JLabel title = new JLabel("Crear Jugador", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(new Color(60, 100, 60));
        main.add(title, BorderLayout.NORTH);

        // Formulario: solo usuario y password
        JPanel form = new JPanel(new GridLayout(2, 2, 8, 12));
        form.setOpaque(false);

        form.add(makeLabel("Usuario:"));
        txtUsername = new JTextField();
        form.add(txtUsername);

        form.add(makeLabel("Password:"));
        txtPassword = new JPasswordField();
        form.add(txtPassword);

        // Hint debajo del form, ancho completo para que no se corte
        JLabel hint = new JLabel("* El password debe tener exactamente 5 caracteres alfanuméricos", SwingConstants.CENTER);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setForeground(new Color(100, 100, 100));

        // Botones
        JPanel botones = new JPanel(new GridLayout(1, 2, 8, 0));
        botones.setOpaque(false);
        JButton btnCreate = makeButton("Crear Jugador", new Color(60, 100, 60));
        JButton btnCancel = makeButton("Cancelar",      new Color(80, 80, 80));
        btnCreate.addActionListener(e -> doCreate());
        btnCancel.addActionListener(e -> doCancel());
        botones.add(btnCreate);
        botones.add(btnCancel);

        // Panel central: form + hint + botones apilados
        JPanel centro = new JPanel(new java.awt.GridBagLayout());
        centro.setOpaque(false);
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0; gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(0, 0, 8, 0);
        gbc.gridy = 0; centro.add(form, gbc);
        gbc.gridy = 1; centro.add(hint, gbc);
        gbc.gridy = 2; gbc.insets = new java.awt.Insets(4, 0, 0, 0);
        centro.add(botones, gbc);

        main.add(centro, BorderLayout.CENTER);

        lblMessage = new JLabel(" ", SwingConstants.CENTER);
        lblMessage.setForeground(new Color(150, 20, 20));
        lblMessage.setFont(new Font("SansSerif", Font.PLAIN, 12));
        main.add(lblMessage, BorderLayout.SOUTH);

        add(main);
    }

    private void doCreate() {
        try {
            String user = txtUsername.getText().trim();
            String pass = new String(txtPassword.getPassword());

            GestorJugadores.ResultadoCreacion result = playerManager.crearJugador(user, pass);

            switch (result) {
                case EXITOSO:
                    startMenu.dispose();
                    MainMenuFrame menu = new MainMenuFrame(dataManager, playerManager);
                    menu.setVisible(true);
                    this.dispose();
                    break;
                case NOMBRE_YA_EXISTE:
                    lblMessage.setText("Ese nombre de usuario ya existe.");
                    break;
                case CONTRASENA_INVALIDA:
                    lblMessage.setText("El password debe tener exactamente 5 caracteres alfanuméricos.");
                    break;
                default:
                    lblMessage.setText("Error al crear el jugador.");
            }
        } catch (Exception e) {
            lblMessage.setText("Error inesperado.");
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
