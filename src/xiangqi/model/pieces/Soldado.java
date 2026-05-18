/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * Soldado (兵/卒) — avanza 1 paso; tras cruzar el río también puede moverse lateral.
 * Nunca retrocede.
 */
/**
 *
 * @author ljmc2
 */
public class Soldado extends Pieza {

    public Soldado(Color color) {
        super(color, "Soldado", color == Color.ROJO ? "兵" : "卒");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            int diferenciaDeFila    = Math.abs(filaDestino - filaOrigen);
            int diferenciaDeColumna = Math.abs(colDestino  - colOrigen);

            // Solo 1 paso en total
            if (diferenciaDeFila + diferenciaDeColumna != 1) return false;

            // Determinar si el soldado está avanzando o retrocediendo
            // ROJO avanza hacia arriba (fila decrece), NEGRO avanza hacia abajo (fila crece)
            boolean estaAvanzando;
            if (color == Color.ROJO) {
                estaAvanzando = (filaDestino < filaOrigen);
            } else {
                estaAvanzando = (filaDestino > filaOrigen);
            }

            // Determinar si ya cruzó el río
            boolean yacruzóElRío;
            if (color == Color.ROJO) {
                yacruzóElRío = Tablero.esLadoNegro(filaOrigen); // ROJO cruzó si está en lado NEGRO
            } else {
                yacruzóElRío = Tablero.esLadoRojo(filaOrigen);   // NEGRO cruzó si está en lado ROJO
            }

            if (!yacruzóElRío) {
                // Antes del río: solo puede avanzar, nunca lateral ni retroceder
                if (!estaAvanzando) return false;
            } else {
                // Después del río: puede avanzar o moverse lateral, nunca retroceder
                boolean estaRetrocediendo = !estaAvanzando && diferenciaDeFila == 1;
                if (estaRetrocediendo) return false;
            }

            return esVaciaOEnemiga(filaDestino, colDestino, tablero);
        } catch (Exception e) {
            return false;
        }
    }
}
