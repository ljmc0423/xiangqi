/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model.pieces;

import xiangqi.model.Tablero;

/**
 * General (將/帥) — la pieza más importante.
 *
 * Movimiento: 1 paso ortogonal (arriba/abajo/izq/der).
 * Restricción: nunca sale del palacio (3x3).
 * Regla especial: si ambos generales quedan en la misma columna
 *                 sin piezas entre ellos → movimiento ilegal.
 */
/**
 *
 * @author ljmc2
 */
public class General extends Pieza {

    public General(Color color) {
        super(color, "General", color == Color.ROJO ? "帥" : "將");
    }

    @Override
    public boolean esMovimientoValido(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino, Tablero tablero) {
        try {
            int diferenciaDeFila    = Math.abs(filaDestino - filaOrigen);
            int diferenciaDeColumna = Math.abs(colDestino  - colOrigen);

            // Exactamente 1 paso ortogonal
            boolean esUnPasoOrtogonal = (diferenciaDeFila == 1 && diferenciaDeColumna == 0)
                                     || (diferenciaDeFila == 0 && diferenciaDeColumna == 1);
            if (!esUnPasoOrtogonal) return false;

            // Destino dentro del palacio correcto
            if (color == Color.ROJO  && !Tablero.enPalacioRojo(filaDestino, colDestino))   return false;
            if (color == Color.NEGRO && !Tablero.enPalacioNegro(filaDestino, colDestino)) return false;

            // No capturar pieza propia
            if (!esVaciaOEnemiga(filaDestino, colDestino, tablero)) return false;

            // Regla de generales enfrentados
            if (generalesQuedarianEnfrentados(filaOrigen, colOrigen, filaDestino, colDestino, tablero)) return false;

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Simula el movimiento y verifica si ambos generales quedarían
     * en la misma columna sin piezas entre ellos (posición ilegal).
     */
    private boolean generalesQuedarianEnfrentados(int filaOrigen, int colOrigen,
                                                   int filaDestino, int colDestino,
                                                   Tablero tablero) {
        try {
            // Buscar al general enemigo
            int filaGeneralEnemigo  = -1;
            int colGeneralEnemigo   = -1;
            for (int fila = 0; fila < Tablero.FILAS; fila++) {
                for (int col = 0; col < Tablero.COLUMNAS; col++) {
                    Pieza pieza = tablero.getPieza(fila, col);
                    if (pieza instanceof General && pieza.getColorPieza() != this.color) {
                        filaGeneralEnemigo = fila;
                        colGeneralEnemigo  = col;
                    }
                }
            }
            if (filaGeneralEnemigo == -1) return false;

            // ¿Quedarían en la misma columna tras el movimiento?
            if (colDestino != colGeneralEnemigo) return false;

            // Contar piezas entre ellos ignorando la posición original de este general
            int filaMin = Math.min(filaDestino, filaGeneralEnemigo) + 1;
            int filaMax = Math.max(filaDestino, filaGeneralEnemigo);
            int piezasEntreMedias = 0;
            for (int fila = filaMin; fila < filaMax; fila++) {
                Pieza pieza = tablero.getPieza(fila, colDestino);
                boolean esPosicionOriginal = (fila == filaOrigen && colDestino == colOrigen);
                if (pieza != null && !esPosicionOriginal) piezasEntreMedias++;
            }

            // Si no hay piezas entre ellos → posición ilegal
            return piezasEntreMedias == 0;
        } catch (Exception e) {
            return false;
        }
    }
}
