/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.logic;

import xiangqi.model.Tablero;
import xiangqi.model.pieces.*;

/**
 * Coloca todas las piezas en sus posiciones iniciales.
 *
 * Versión americana del Xiangqi:
 *   Fila 0  = lado NEGRO (arriba)CAMBIAR ROJO NEGRO/REVISAR
 *   Fila 9  = lado ROJO  (abajo)
 */
/**
 *
 * @author ljmc2
 */
public class ConfiguracionTablero {

    public static void colocarPiezasIniciales(Tablero tablero) {
        try {
            colocarPiezasNegras(tablero);
            colocarPiezasRojas(tablero);
        } catch (Exception e) { /* nunca tronar */ }
    }

    // Alias para compatibilidad
    public static void setup(Tablero tablero) {
        colocarPiezasIniciales(tablero);
    }

    private static void colocarPiezasNegras(Tablero tablero) {
        Pieza.Color negro = Pieza.Color.NEGRO;

        // Fila 0 — piezas principales
        tablero.setPieza(0, 0, new Carro(negro));
        tablero.setPieza(0, 1, new Caballo(negro));
        tablero.setPieza(0, 2, new Elefante(negro));
        tablero.setPieza(0, 3, new Asesor(negro));
        tablero.setPieza(0, 4, new General(negro));
        tablero.setPieza(0, 5, new Asesor(negro));
        tablero.setPieza(0, 6, new Elefante(negro));
        tablero.setPieza(0, 7, new Caballo(negro));
        tablero.setPieza(0, 8, new Carro(negro));

        // Fila 2 — cañones
        tablero.setPieza(2, 1, new Canon(negro));
        tablero.setPieza(2, 7, new Canon(negro));

        // Fila 3 — soldados
        tablero.setPieza(3, 0, new Soldado(negro));
        tablero.setPieza(3, 2, new Soldado(negro));
        tablero.setPieza(3, 4, new Soldado(negro));
        tablero.setPieza(3, 6, new Soldado(negro));
        tablero.setPieza(3, 8, new Soldado(negro));
    }

    private static void colocarPiezasRojas(Tablero tablero) {
        Pieza.Color rojo = Pieza.Color.ROJO;

        // Fila 9 — piezas principales
        tablero.setPieza(9, 0, new Carro(rojo));
        tablero.setPieza(9, 1, new Caballo(rojo));
        tablero.setPieza(9, 2, new Elefante(rojo));
        tablero.setPieza(9, 3, new Asesor(rojo));
        tablero.setPieza(9, 4, new General(rojo));
        tablero.setPieza(9, 5, new Asesor(rojo));
        tablero.setPieza(9, 6, new Elefante(rojo));
        tablero.setPieza(9, 7, new Caballo(rojo));
        tablero.setPieza(9, 8, new Carro(rojo));

        // Fila 7 — cañones
        tablero.setPieza(7, 1, new Canon(rojo));
        tablero.setPieza(7, 7, new Canon(rojo));

        // Fila 6 — soldados
        tablero.setPieza(6, 0, new Soldado(rojo));
        tablero.setPieza(6, 2, new Soldado(rojo));
        tablero.setPieza(6, 4, new Soldado(rojo));
        tablero.setPieza(6, 6, new Soldado(rojo));
        tablero.setPieza(6, 8, new Soldado(rojo));
    }
}
