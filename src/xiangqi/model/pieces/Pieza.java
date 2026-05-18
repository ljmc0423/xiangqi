/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.interfaces.IMovible;
import xiangqi.model.Tablero;

/**
 * Clase abstracta base para todas las piezas del Xiangqi.
 *
 * REQUISITO: clase abstracta con función abstracta (esMovimientoValido).
 * Cada pieza concreta DEBE implementar su propia lógica de movimiento.
 */
/**
 *
 * @author ljmc2
 */
public abstract class Pieza implements IMovible {

    public enum Color { ROJO, NEGRO }

    protected Color  color;
    protected String nombre;
    protected String simbolo;

    public Pieza(Color color, String nombre, String simbolo) {
        this.color   = color;
        this.nombre  = nombre;
        this.simbolo = simbolo;
    }

    public Color  getColorPieza() { return color; }
    public String getNombrePieza(){ return nombre; }
    public String getSimbolo()    { return simbolo; }

    /**
     * FUNCIÓN ABSTRACTA — cada subclase define sus movimientos válidos.
     */
    @Override
    public abstract boolean esMovimientoValido(int filaOrigen, int colOrigen,
                                               int filaDestino, int colDestino,
                                               Tablero tablero);

    /**
     * Verifica si la casilla destino está vacía o tiene una pieza enemiga.
     */
    protected boolean esVaciaOEnemiga(int fila, int columna, Tablero tablero) {
        Pieza piezaDestino = tablero.getPieza(fila, columna);
        return piezaDestino == null || piezaDestino.getColorPieza() != this.color;
    }

    @Override
    public String toString() {
        return color + "_" + nombre;
    }
}
