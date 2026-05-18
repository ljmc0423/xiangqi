/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model;

import java.time.LocalDateTime;

/**
 * Representa un jugador registrado en el sistema.
 */
/**
 *
 * @author ljmc2
 */
public class Jugador {

    private String nombreUsuario;
    private String contrasena;
    private int    puntos;
    private LocalDateTime fechaRegistro;
    private boolean activo;

    public Jugador(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena    = contrasena;
        this.puntos        = 0;
        this.fechaRegistro = LocalDateTime.now();
        this.activo        = true;
    }

    public String        getNombreUsuario()  { return nombreUsuario; }
    public String        getContrasena()     { return contrasena; }
    public int           getPuntos()         { return puntos; }
    public LocalDateTime getFechaRegistro()  { return fechaRegistro; }
    public boolean       estaActivo()        { return activo; }

    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public void setPuntos(int puntos)            { this.puntos = puntos; }
    public void setActivo(boolean activo)        { this.activo = activo; }

    public void agregarPuntos(int cantidad) {
        this.puntos += cantidad;
    }

    @Override
    public String toString() {
        return "Jugador{usuario='" + nombreUsuario + "', puntos=" + puntos + ", activo=" + activo + "}";
    }
}
