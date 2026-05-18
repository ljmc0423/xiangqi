/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.data;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.model.RegistroPartida;
import xiangqi.model.Jugador;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ljmc2
 */
public class GestorDatosEnMemoria implements IGestorDatos {

    private final List<Jugador> listaJugadores = new ArrayList<>();
    private final List<RegistroPartida> listaLogs = new ArrayList<>();

    //Jugadores
    @Override
    public boolean crearJugador(Jugador jugador) {
        try {
            boolean nombreYaExiste = buscarJugador(jugador.getNombreUsuario()) != null;
            if (nombreYaExiste) {
                return false;
            }
            listaJugadores.add(jugador);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Jugador buscarJugador(String nombreUsuario) {
        try {
            for (Jugador jugador : listaJugadores) {
                if (jugador.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                    return jugador;
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return null;
    }

    @Override
    public boolean actualizarJugador(Jugador jugadorActualizado) {
        try {
            for (int i = 0; i < listaJugadores.size(); i++) {
                boolean esElMismoJugador = listaJugadores.get(i)
                        .getNombreUsuario().equalsIgnoreCase(jugadorActualizado.getNombreUsuario());
                if (esElMismoJugador) {
                    listaJugadores.set(i, jugadorActualizado);
                    return true;
                }
            }
        } catch (Exception e) {
            /* nunca tronar */ }
        return false;
    }

    @Override
    public boolean eliminarJugador(String nombreUsuario) {
        try {
            return listaJugadores.removeIf(
                    jugador -> jugador.getNombreUsuario().equalsIgnoreCase(nombreUsuario)
            );
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<Jugador> obtenerJugadoresActivos() {
        List<Jugador> jugadoresActivos = new ArrayList<>();
        try {
            for (Jugador jugador : listaJugadores) {
                if (jugador.estaActivo()) {
                    jugadoresActivos.add(jugador);
                }
            }
        } catch (Exception e) {
            /* nunca tronar */ }
        return jugadoresActivos;
    }

    // --- Logs ---
    @Override
    public boolean guardarLogDePartida(RegistroPartida log) {
        try {
            listaLogs.add(0, log); // inserta al frente → más reciente primero
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<RegistroPartida> obtenerLogsPorJugador(String nombreUsuario) {
        List<RegistroPartida> logsDelJugador = new ArrayList<>();
        try {
            for (RegistroPartida log : listaLogs) {
                boolean esGanador = log.getNombreGanador().equalsIgnoreCase(nombreUsuario);
                boolean esPerdedor = log.getNombrePerdedor().equalsIgnoreCase(nombreUsuario);
                if (esGanador || esPerdedor) {
                    logsDelJugador.add(log);
                }
            }
        } catch (Exception e) {
            /* nunca tronar */ }
        return logsDelJugador;
    }
}
