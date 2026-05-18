/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Oficial/Asesor (仕/士) — 1 casilla diagonal, solo dentro del palacio.
 */
/**
 *
 * @author ljmc2
 */
public class Asesor extends Pieza {

    public Asesor(Color color) {
        super(color, "Oficial", color == Color.ROJO ? "仕" : "士");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            int diferenciaDeFila    = Math.abs(filaDestino - filaOrigen);
            int diferenciaDeColumna = Math.abs(colDestino  - colOrigen);

            // Exactamente 1 casilla en diagonal
            if (diferenciaDeFila != 1 || diferenciaDeColumna != 1) return false;

            // Destino dentro del palacio correcto
            if (color == Color.ROJO  && !Tablero.enPalacioRojo(filaDestino, colDestino))   return false;
            if (color == Color.NEGRO && !Tablero.enPalacioNegro(filaDestino, colDestino)) return false;

            return esVaciaOEnemiga(filaDestino, colDestino, tablero);
        } catch (Exception e) {
            return false;
        }
    }
}
