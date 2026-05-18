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
 * Menú de Inicio — primer frame que ve el usuario.
 * Opciones: Log In / Crear Jugador / Salir.
 */
/**
 *
 * @author ljmc2
 */
public class StartMenuFrame extends JFrame {

    private final IGestorDatos  dataManager;
    private final GestorJugadores playerManager;

    public StartMenuFrame(IGestorDatos dataManager) {
        this.dataManager   = dataManager;
        this.playerManager = new GestorJugadores(dataManager);
        buildUI();
    }

    private void buildUI() {
        setTitle("Xiangqi — Menú de Inicio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 340);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 50, 30, 50));
        main.setBackground(new Color(245, 235, 210));

        // Título
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 4));
        titlePanel.setOpaque(false);

        JLabel lblTitle = new JLabel("♟  XIANGQI", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Serif", Font.BOLD, 32));
        lblTitle.setForeground(new Color(150, 20, 20));

        JLabel lblSub = new JLabel("Ajedrez Chino", SwingConstants.CENTER);
        lblSub.setFont(new Font("Serif", Font.ITALIC, 15));
        lblSub.setForeground(new Color(100, 60, 10));

        titlePanel.add(lblTitle);
        titlePanel.add(lblSub);
        main.add(titlePanel, BorderLayout.NORTH);

        // Botones
        JPanel buttons = new JPanel(new GridLayout(3, 1, 0, 14));
        buttons.setOpaque(false);

        JButton btnLogin  = makeButton("Iniciar Sesión",  new Color(150, 20, 20));
        JButton btnCreate = makeButton("Crear Jugador",   new Color(60, 100, 60));
        JButton btnExit   = makeButton("Salir",           new Color(80, 80, 80));

        btnLogin.addActionListener(e  -> doLogin());
        btnCreate.addActionListener(e -> doCreate());
        btnExit.addActionListener(e   -> System.exit(0));

        buttons.add(btnLogin);
        buttons.add(btnCreate);
        buttons.add(btnExit);

        main.add(buttons, BorderLayout.CENTER);
        add(main);
    }

    private void doLogin() {
        this.setVisible(false);
        LoginFrame iniciarSesion = new LoginFrame(dataManager, playerManager, this);
        iniciarSesion.setVisible(true);
    }

    private void doCreate() {
        this.setVisible(false);
        CreatePlayerFrame create = new CreatePlayerFrame(dataManager, playerManager, this);
        create.setVisible(true);
    }

    private JButton makeButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(0, 42));
        return btn;
    }
}
