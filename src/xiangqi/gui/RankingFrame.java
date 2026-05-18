/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.logic.GestorJugadores;
import xiangqi.model.Jugador;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Ventana de Ranking — muestra jugadores activos ordenados por puntos.
 */
/**
 *
 * @author ljmc2
 */
public class RankingFrame extends JFrame {

    public RankingFrame(GestorJugadores playerManager, JFrame parent) {
        buildUI(playerManager, parent);
    }

    private void buildUI(GestorJugadores playerManager, JFrame parent) {
        setTitle("Ranking de Jugadores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 380);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        main.setBackground(new Color(245, 235, 210));

        JLabel title = new JLabel("🏆  Ranking de Jugadores", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setForeground(new Color(150, 100, 0));
        main.add(title, BorderLayout.NORTH);

        // Tabla
        String[] cols = {"Posición", "Usuario", "Puntos"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Jugador> ranking = playerManager.getRanking();
        for (int i = 0; i < ranking.size(); i++) {
            Jugador p = ranking.get(i);
            String pos = (i == 0) ? "🥇 1" : (i == 1) ? "🥈 2" : (i == 2) ? "🥉 3"
                         : String.valueOf(i + 1);
            model.addRow(new Object[]{pos, p.getNombreUsuario(), p.getPuntos()});
        }

        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setBackground(new Color(255, 250, 235));

        main.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnClose = new JButton("Cerrar");
        btnClose.setBackground(new Color(80, 80, 80));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(e -> dispose());
        main.add(btnClose, BorderLayout.SOUTH);

        add(main);
    }
}
