/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.gui;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.model.RegistroPartida;
import xiangqi.model.Jugador;
import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Ventana de Logs — muestra el historial de partidas del jugador loggeado,
 * del más reciente al más viejo.
 */
/**
 *
 * @author ljmc2
 */
public class LogsFrame extends JFrame {

    public LogsFrame(IGestorDatos dataManager, Jugador player, JFrame parent) {
        buildUI(dataManager, player, parent);
    }

    private void buildUI(IGestorDatos dataManager, Jugador player, JFrame parent) {
        setTitle("Mis Últimos Partidos — " + player.getNombreUsuario());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 400);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        main.setBackground(new Color(245, 235, 210));

        JLabel title = new JLabel("📋  Mis Últimos Partidos", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setForeground(new Color(20, 80, 40));
        main.add(title, BorderLayout.NORTH);

        // Lista de logs
        List<RegistroPartida> logs = dataManager.obtenerLogsPorJugador(player.getNombreUsuario());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        if (logs.isEmpty()) {
            listModel.addElement("No hay partidas registradas aún.");
        } else {
            for (RegistroPartida log : logs) {
                listModel.addElement(log.getResumen());
            }
        }

        JList<String> logList = new JList<>(listModel);
        logList.setFont(new Font("SansSerif", Font.PLAIN, 12));
        logList.setBackground(new Color(255, 250, 235));
        logList.setCellRenderer(new LogCellRenderer());

        main.add(new JScrollPane(logList), BorderLayout.CENTER);

        JButton btnClose = new JButton("Cerrar");
        btnClose.setBackground(new Color(80, 80, 80));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(e -> dispose());
        main.add(btnClose, BorderLayout.SOUTH);

        add(main);
    }

    /** Renderer para colorear según ganó o perdió */
    private static class LogCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
            try {
                String text = value.toString();
                if (!isSelected) {
                    label.setBackground(index % 2 == 0
                            ? new Color(255, 250, 235)
                            : new Color(240, 235, 215));
                }
                label.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
            } catch (Exception e) { /* nunca tronar */ }
            return label;
        }
    }
}
