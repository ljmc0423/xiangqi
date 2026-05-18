/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.interfaces;

import xiangqi.model.Tablero;

/**
 * Contrato que toda pieza debe cumplir para validar sus movimientos.
 */
/**
 *
 * @author ljmc2
 */
public interface IMovible {
    boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino,
                               Tablero tablero);
}
