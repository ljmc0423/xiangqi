/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi;

import xiangqi.data.GestorDatosEnMemoria;
import xiangqi.interfaces.IGestorDatos;
import xiangqi.gui.StartMenuFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author ljmc2
 */
public class Main {

    public static void main(String[] args) {
        IGestorDatos dataManager = new GestorDatosEnMemoria();

        SwingUtilities.invokeLater(() -> {
            StartMenuFrame startMenu = new StartMenuFrame(dataManager);
            startMenu.setVisible(true);
        });
    }
}
