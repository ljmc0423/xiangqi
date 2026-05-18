/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.interfaces;

import xiangqi.model.Jugador;
import xiangqi.model.RegistroPartida;
import java.util.List;

/**
 * Contrato para toda operación de almacenamiento de datos.
 * La implementación actual usa ArrayLists en memoria.
 * Se puede reemplazar por archivos o base de datos
 * sin modificar el resto del código.
 */
/**
 *
 * @author ljmc2
 */
public interface IGestorDatos {

    // --- Jugadores ---
    boolean crearJugador(Jugador jugador);
    Jugador buscarJugador(String nombreUsuario);
    boolean actualizarJugador(Jugador jugador);
    boolean eliminarJugador(String nombreUsuario);
    List<Jugador> obtenerJugadoresActivos();

    // --- Logs de partidas ---
    boolean guardarLogDePartida(RegistroPartida log);
    List<RegistroPartida> obtenerLogsPorJugador(String nombreUsuario);
}
