/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Caballo (馬/傌) — movimiento en L: 1 paso ortogonal + 1 paso diagonal.
 * Bloqueado si hay una pieza en la casilla del primer paso ortogonal.
 */
/**
 *
 * @author ljmc2
 */
public class Caballo extends Pieza {

    public Caballo(Color color) {
        super(color, "Caballo", color == Color.ROJO ? "傌" : "馬");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            int diferenciaDeFila    = Math.abs(filaDestino - filaOrigen);
            int diferenciaDeColumna = Math.abs(colDestino  - colOrigen);

            // Movimiento en L: (2 filas + 1 col) o (1 fila + 2 cols)
            boolean esMovimientoEnL = (diferenciaDeFila == 2 && diferenciaDeColumna == 1)
                                   || (diferenciaDeFila == 1 && diferenciaDeColumna == 2);
            if (!esMovimientoEnL) return false;

            // Verificar que el primer paso ortogonal esté libre (bloqueo del caballo)
            int filaPrimerPaso;
            int columnaPrimerPaso;
            if (diferenciaDeFila == 2) {
                // Se mueve 2 en fila → el bloqueo es en dirección de la fila
                filaPrimerPaso    = filaOrigen + (filaDestino > filaOrigen ? 1 : -1);
                columnaPrimerPaso = colOrigen;
            } else {
                // Se mueve 2 en columna → el bloqueo es en dirección de la columna
                filaPrimerPaso    = filaOrigen;
                columnaPrimerPaso = colOrigen + (colDestino > colOrigen ? 1 : -1);
            }

            if (!tablero.estaVacia(filaPrimerPaso, columnaPrimerPaso)) return false;

            return esVaciaOEnemiga(filaDestino, colDestino, tablero);
        } catch (Exception e) {
            return false;
        }
    }
}
