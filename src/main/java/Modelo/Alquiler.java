/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDateTime;

/**
 *
 * @author Gemit
 */
public record Alquiler(int id, LocalDateTime fechaAlquiler, LocalDateTime fechaDevolucion,
                       int idCliente, int idPelicula) {
}
