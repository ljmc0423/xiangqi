/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.logic;

import xiangqi.interfaces.IGestorDatos;
import xiangqi.model.Jugador;
import java.util.ArrayList;
import java.util.List;

/**
 * Maneja toda la lógica de cuentas de jugadores.
 * La GUI llama a esta clase; esta clase llama a IGestorDatos.
 *
 * Función recursiva:
 *   3. ordenarPorPuntosRecursivo() — merge sort para el ranking
 */
/**
 *
 * @author ljmc2
 */
public class GestorJugadores {

    private final IGestorDatos gestorDatos;
    private Jugador jugadorConSesion;

    public GestorJugadores(IGestorDatos gestorDatos) {
        this.gestorDatos      = gestorDatos;
        this.jugadorConSesion = null;
    }

    // -------------------------------------------------------------------------
    // Login / Logout
    // -------------------------------------------------------------------------

    public boolean iniciarSesion(String nombreUsuario, String contrasena) {
        try {
            if (nombreUsuario == null || contrasena == null) return false;
            Jugador jugador = gestorDatos.buscarJugador(nombreUsuario.trim());
            if (jugador == null)              return false;
            if (!jugador.estaActivo())        return false;
            if (!jugador.getContrasena().equals(contrasena)) return false;
            jugadorConSesion = jugador;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void cerrarSesion() { jugadorConSesion = null; }

    public Jugador  getJugadorConSesion() { return jugadorConSesion; }
    public boolean  estaLoggeado()        { return jugadorConSesion != null; }

    // -------------------------------------------------------------------------
    // Crear jugador
    // -------------------------------------------------------------------------

    public enum ResultadoCreacion {
        EXITOSO, NOMBRE_YA_EXISTE, CONTRASENA_INVALIDA, ERROR
    }

    public ResultadoCreacion crearJugador(String nombreUsuario, String contrasena) {
        try {
            if (nombreUsuario == null || nombreUsuario.trim().isEmpty())
                return ResultadoCreacion.ERROR;
            if (!contrasenaEsValida(contrasena))
                return ResultadoCreacion.CONTRASENA_INVALIDA;

            String nombreLimpio = nombreUsuario.trim();
            if (gestorDatos.buscarJugador(nombreLimpio) != null)
                return ResultadoCreacion.NOMBRE_YA_EXISTE;

            Jugador nuevoJugador = new Jugador(nombreLimpio, contrasena);
            if (!gestorDatos.crearJugador(nuevoJugador)) return ResultadoCreacion.ERROR;

            jugadorConSesion = nuevoJugador;
            return ResultadoCreacion.EXITOSO;
        } catch (Exception e) {
            return ResultadoCreacion.ERROR;
        }
    }

    // -------------------------------------------------------------------------
    // Cambiar contraseña
    // -------------------------------------------------------------------------

    public enum ResultadoCambioContrasena {
        EXITOSO, CONTRASENA_ACTUAL_INCORRECTA, CONTRASENA_NUEVA_INVALIDA, NO_HAY_SESION, ERROR
    }

    public ResultadoCambioContrasena cambiarContrasena(String contrasenaActual, String contrasenaNueva) {
        try {
            if (!estaLoggeado()) return ResultadoCambioContrasena.NO_HAY_SESION;
            if (!jugadorConSesion.getContrasena().equals(contrasenaActual))
                return ResultadoCambioContrasena.CONTRASENA_ACTUAL_INCORRECTA;
            if (!contrasenaEsValida(contrasenaNueva))
                return ResultadoCambioContrasena.CONTRASENA_NUEVA_INVALIDA;
            jugadorConSesion.setContrasena(contrasenaNueva);
            gestorDatos.actualizarJugador(jugadorConSesion);
            return ResultadoCambioContrasena.EXITOSO;
        } catch (Exception e) {
            return ResultadoCambioContrasena.ERROR;
        }
    }

    // -------------------------------------------------------------------------
    // Eliminar cuenta
    // -------------------------------------------------------------------------

    public enum ResultadoEliminacion {
        EXITOSO, CONTRASENA_INCORRECTA, NO_HAY_SESION, ERROR
    }

    public ResultadoEliminacion eliminarCuenta(String contrasenaConfirmacion) {
        try {
            if (!estaLoggeado()) return ResultadoEliminacion.NO_HAY_SESION;
            if (!jugadorConSesion.getContrasena().equals(contrasenaConfirmacion))
                return ResultadoEliminacion.CONTRASENA_INCORRECTA;
            if (!gestorDatos.eliminarJugador(jugadorConSesion.getNombreUsuario()))
                return ResultadoEliminacion.ERROR;
            jugadorConSesion = null;
            return ResultadoEliminacion.EXITOSO;
        } catch (Exception e) {
            return ResultadoEliminacion.ERROR;
        }
    }

    // -------------------------------------------------------------------------
    // Ranking
    // -------------------------------------------------------------------------

    public List<Jugador> getRanking() {
        try {
            return ordenarPorPuntosRecursivo(gestorDatos.obtenerJugadoresActivos());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // -------------------------------------------------------------------------
    // FUNCIÓN RECURSIVA 3: Merge Sort para el ranking
    // -------------------------------------------------------------------------

    private List<Jugador> ordenarPorPuntosRecursivo(List<Jugador> lista) {
        try {
            if (lista.size() <= 1) return lista;
            int mitad = lista.size() / 2;
            List<Jugador> izquierda = ordenarPorPuntosRecursivo(new ArrayList<>(lista.subList(0, mitad)));
            List<Jugador> derecha   = ordenarPorPuntosRecursivo(new ArrayList<>(lista.subList(mitad, lista.size())));
            return combinarListasOrdenadas(izquierda, derecha);
        } catch (Exception e) {
            return lista;
        }
    }

    private List<Jugador> combinarListasOrdenadas(List<Jugador> izquierda, List<Jugador> derecha) {
        List<Jugador> resultado = new ArrayList<>();
        try {
            int i = 0, j = 0;
            while (i < izquierda.size() && j < derecha.size()) {
                if (izquierda.get(i).getPuntos() >= derecha.get(j).getPuntos()) {
                    resultado.add(izquierda.get(i++));
                } else {
                    resultado.add(derecha.get(j++));
                }
            }
            while (i < izquierda.size()) resultado.add(izquierda.get(i++));
            while (j < derecha.size())   resultado.add(derecha.get(j++));
        } catch (Exception e) { /* nunca tronar */ }
        return resultado;
    }

    // -------------------------------------------------------------------------
    // Oponentes disponibles
    // -------------------------------------------------------------------------

    public List<Jugador> getOponentesDisponibles() {
        List<Jugador> oponentes = new ArrayList<>();
        try {
            for (Jugador j : gestorDatos.obtenerJugadoresActivos()) {
                if (!j.getNombreUsuario().equalsIgnoreCase(jugadorConSesion.getNombreUsuario()))
                    oponentes.add(j);
            }
        } catch (Exception e) { /* nunca tronar */ }
        return oponentes;
    }

    // -------------------------------------------------------------------------
    // Validaciones
    // -------------------------------------------------------------------------

    public static boolean contrasenaEsValida(String contrasena) {
        try {
            if (contrasena == null) return false;
            return contrasena.matches("[a-zA-Z0-9]{5}");
        } catch (Exception e) {
            return false;
        }
    }
}
