/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Cañón (砲/炮) — se mueve como el carro, pero captura saltando exactamente 1 pieza ("pantalla").
 */
/**
 *
 * @author ljmc2
 */
public class Canon extends Pieza {

    public Canon(Color color) {
        super(color, "Canon", color == Color.ROJO ? "炮" : "砲");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            // Debe moverse en línea recta
            boolean mismaFila    = filaOrigen == filaDestino;
            boolean mismaColumna = colOrigen  == colDestino;
            if (!mismaFila && !mismaColumna) return false;
            if (mismaFila && mismaColumna)   return false;

            int piezasEntreMedias = tablero.contarPiezasEntreMedias(filaOrigen, colOrigen, filaDestino, colDestino);
            Pieza piezaDestino    = tablero.getPieza(filaDestino, colDestino);

            if (piezaDestino == null) {
                // Movimiento sin captura: camino completamente despejado
                return piezasEntreMedias == 0;
            } else {
                // Captura: debe haber EXACTAMENTE 1 pieza intermedia (la "pantalla")
                // y la pieza destino debe ser enemiga
                boolean hayExactamenteUnaPantalla = piezasEntreMedias == 1;
                boolean destinoEsEnemigo          = piezaDestino.getColorPieza() != this.color;
                return hayExactamenteUnaPantalla && destinoEsEnemigo;
            }
        } catch (Exception e) {
            return false;
        }
    }
}
