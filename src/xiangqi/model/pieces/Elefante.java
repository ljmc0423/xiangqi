/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Elefante (象/相) — 2 casillas en diagonal, no cruza el río.
 * Bloqueado si hay pieza en la casilla intermedia ("ojo del elefante").
 */
/**
 *
 * @author ljmc2
 */
public class Elefante extends Pieza {

    public Elefante(Color color) {
        super(color, "Elefante", color == Color.ROJO ? "相" : "象");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            int diferenciaDeFila    = Math.abs(filaDestino - filaOrigen);
            int diferenciaDeColumna = Math.abs(colDestino  - colOrigen);

            // Exactamente 2 casillas en diagonal
            if (diferenciaDeFila != 2 || diferenciaDeColumna != 2) return false;

            // No puede cruzar el río
            if (color == Color.ROJO  && !Tablero.esLadoRojo(filaDestino))   return false;
            if (color == Color.NEGRO && !Tablero.esLadoNegro(filaDestino)) return false;

            // El "ojo del elefante" (casilla intermedia) debe estar libre
            int filaOjo   = (filaOrigen + filaDestino) / 2;
            int columnaOjo = (colOrigen  + colDestino)  / 2;
            if (!tablero.estaVacia(filaOjo, columnaOjo)) return false;

            return esVaciaOEnemiga(filaDestino, colDestino, tablero);
        } catch (Exception e) {
            return false;
        }
    }
}
