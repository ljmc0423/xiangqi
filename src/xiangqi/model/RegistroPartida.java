/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package xiangqi.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Registro final de una partida terminada.
 */
/**
 *
 * @author ljmc2
 */
public class RegistroPartida {

    public enum MotivoFin { CAPTURA, RETIRO }

    private String    nombreGanador;
    private String    nombrePerdedor;
    private MotivoFin motivoFin;
    private LocalDateTime fechaHora;

    public RegistroPartida(String nombreGanador, String nombrePerdedor, MotivoFin motivoFin) {
        this.nombreGanador  = nombreGanador;
        this.nombrePerdedor = nombrePerdedor;
        this.motivoFin      = motivoFin;
        this.fechaHora      = LocalDateTime.now();
    }

    public String        getNombreGanador()  { return nombreGanador; }
    public String        getNombrePerdedor() { return nombrePerdedor; }
    public MotivoFin     getMotivoFin()      { return motivoFin; }
    public LocalDateTime getFechaHora()      { return fechaHora; }

    public String getResumen() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        if (motivoFin == MotivoFin.RETIRO) {
            return String.format("[%s] %s SE HA RETIRADO, FELICIDADES %s, HAS GANADO 3 PUNTOS",
                    fechaHora.format(formato), nombrePerdedor, nombreGanador);
        } else {
            return String.format("[%s] %s VENCIO A %s, FELICIDADES %s HAS GANADO 3 PUNTOS",
                    fechaHora.format(formato), nombreGanador, nombrePerdedor, nombreGanador);
        }
    }
}
