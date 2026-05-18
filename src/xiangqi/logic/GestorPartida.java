/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.logic;

import xiangqi.model.Tablero;
import xiangqi.model.RegistroPartida;
import xiangqi.model.Jugador;
import xiangqi.model.pieces.General;
import xiangqi.model.pieces.Pieza;
import xiangqi.interfaces.IGestorDatos;

/**
 * Maneja el flujo completo de una partida:
 *   - Turno actual
 *   - Validación y ejecución de movimientos
 *   - Detección de fin de juego (captura del General o retiro)
 *   - Actualización de puntos y guardado del log
 *
 * Funciones recursivas:
 *   1. buscarGeneralRecursivo()  — busca el General en el tablero
 *   2. contarPiezasRecursivo()   — cuenta piezas activas de un color
 */
/**
 *
 * @author ljmc2
 */
public class GestorPartida {

    public enum EstadoJuego { EN_CURSO, TERMINADO }

    private final Tablero    tablero;
    private final Jugador    jugadorRojo;
    private final Jugador    jugadorNegro;
    private final IGestorDatos gestorDatos;

    private Pieza.Color           turnoActual;
    private EstadoJuego           estadoJuego;
    private Jugador               ganador;
    private Jugador               perdedor;
    private RegistroPartida.MotivoFin motivoFin;

    private Runnable alCambiarTablero;
    private Runnable alTerminarJuego;

    public GestorPartida(Jugador jugadorRojo, Jugador jugadorNegro, IGestorDatos gestorDatos) {
        this.jugadorRojo  = jugadorRojo;
        this.jugadorNegro = jugadorNegro;
        this.gestorDatos  = gestorDatos;
        this.tablero      = new Tablero();
        this.turnoActual  = Pieza.Color.ROJO;
        this.estadoJuego  = EstadoJuego.EN_CURSO;
        ConfiguracionTablero.colocarPiezasIniciales(tablero);
    }

    // -------------------------------------------------------------------------
    // Intentar mover
    // -------------------------------------------------------------------------

    public boolean intentarMover(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        try {
            if (estadoJuego == EstadoJuego.TERMINADO) return false;

            Pieza piezaSeleccionada = tablero.getPieza(filaOrigen, colOrigen);
            if (piezaSeleccionada == null) return false;

            boolean esDelJugadorActual = piezaSeleccionada.getColorPieza() == turnoActual;
            if (!esDelJugadorActual) return false;

            boolean movimientoEsValido = piezaSeleccionada.esMovimientoValido(
                    filaOrigen, colOrigen, filaDestino, colDestino, tablero);
            if (!movimientoEsValido) return false;

            Pieza piezaCapturada = tablero.moverPieza(filaOrigen, colOrigen, filaDestino, colDestino);

            if (alCambiarTablero != null) alCambiarTablero.run();

            if (piezaCapturada instanceof General) {
                terminarJuego(turnoActual, RegistroPartida.MotivoFin.CAPTURA);
                return true;
            }

            cambiarTurno();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void rendirse() {
        try {
            if (estadoJuego == EstadoJuego.TERMINADO) return;
            Pieza.Color colorGanador = (turnoActual == Pieza.Color.ROJO)
                    ? Pieza.Color.NEGRO : Pieza.Color.ROJO;
            terminarJuego(colorGanador, RegistroPartida.MotivoFin.RETIRO);
        } catch (Exception e) { /* nunca tronar */ }
    }

    // -------------------------------------------------------------------------
    // Fin del juego
    // -------------------------------------------------------------------------

    private void terminarJuego(Pieza.Color colorGanador, RegistroPartida.MotivoFin motivo) {
        try {
            estadoJuego = EstadoJuego.TERMINADO;
            motivoFin   = motivo;

            ganador  = (colorGanador == Pieza.Color.ROJO) ? jugadorRojo  : jugadorNegro;
            perdedor = (colorGanador == Pieza.Color.ROJO) ? jugadorNegro : jugadorRojo;

            ganador.agregarPuntos(3);
            gestorDatos.actualizarJugador(ganador);

            RegistroPartida logDePartida = new RegistroPartida(
                    ganador.getNombreUsuario(), perdedor.getNombreUsuario(), motivo);
            gestorDatos.guardarLogDePartida(logDePartida);

            if (alTerminarJuego != null) alTerminarJuego.run();
        } catch (Exception e) { /* nunca tronar */ }
    }

    // -------------------------------------------------------------------------
    // FUNCIÓN RECURSIVA 1: buscarGeneralRecursivo
    // -------------------------------------------------------------------------

    public int[] buscarGeneral(Pieza.Color color) {
        return buscarGeneralRecursivo(color, 0, 0);
    }

    private int[] buscarGeneralRecursivo(Pieza.Color color, int fila, int columna) {
        try {
            if (fila >= Tablero.FILAS) return null;

            int siguienteColumna = (columna + 1) % Tablero.COLUMNAS;
            int siguienteFila    = (siguienteColumna == 0) ? fila + 1 : fila;

            Pieza pieza = tablero.getPieza(fila, columna);
            if (pieza instanceof General && pieza.getColorPieza() == color) {
                return new int[]{fila, columna};
            }

            return buscarGeneralRecursivo(color, siguienteFila, siguienteColumna);
        } catch (Exception e) {
            return null;
        }
    }

    // -------------------------------------------------------------------------
    // FUNCIÓN RECURSIVA 2: contarPiezasRecursivo
    // -------------------------------------------------------------------------

    public int contarPiezasPorColor(Pieza.Color color) {
        return contarPiezasRecursivo(color, 0, 0);
    }

    private int contarPiezasRecursivo(Pieza.Color color, int fila, int columna) {
        try {
            if (fila >= Tablero.FILAS) return 0;

            int siguienteColumna = (columna + 1) % Tablero.COLUMNAS;
            int siguienteFila    = (siguienteColumna == 0) ? fila + 1 : fila;

            Pieza pieza = tablero.getPieza(fila, columna);
            int conteoActual = (pieza != null && pieza.getColorPieza() == color) ? 1 : 0;

            return conteoActual + contarPiezasRecursivo(color, siguienteFila, siguienteColumna);
        } catch (Exception e) {
            return 0;
        }
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public Tablero                    getTablero()            { return tablero; }
    public Pieza.Color                getTurnoActual()        { return turnoActual; }
    public EstadoJuego                getEstadoJuego()        { return estadoJuego; }
    public Jugador                    getGanador()            { return ganador; }
    public Jugador                    getPerdedor()           { return perdedor; }
    public RegistroPartida.MotivoFin  getMotivoFin()          { return motivoFin; }
    public Jugador                    getJugadorRojo()        { return jugadorRojo; }
    public Jugador                    getJugadorNegro()       { return jugadorNegro; }

    public String getMensajeDeVictoria() {
        try {
            if (estadoJuego != EstadoJuego.TERMINADO) return "";
            if (motivoFin == RegistroPartida.MotivoFin.RETIRO) {
                return perdedor.getNombreUsuario() + " SE HA RETIRADO, FELICIDADES "
                        + ganador.getNombreUsuario() + ", HAS GANADO 3 PUNTOS";
            } else {
                return ganador.getNombreUsuario() + " VENCIO A " + perdedor.getNombreUsuario()
                        + ", FELICIDADES " + ganador.getNombreUsuario() + " HAS GANADO 3 PUNTOS";
            }
        } catch (Exception e) {
            return "";
        }
    }

    public Jugador getJugadorActual() {
        return (turnoActual == Pieza.Color.ROJO) ? jugadorRojo : jugadorNegro;
    }

    public void setAlCambiarTablero(Runnable listener) { this.alCambiarTablero = listener; }
    public void setAlTerminarJuego(Runnable listener)  { this.alTerminarJuego  = listener; }

    private void cambiarTurno() {
        turnoActual = (turnoActual == Pieza.Color.ROJO) ? Pieza.Color.NEGRO : Pieza.Color.ROJO;
    }
}
