/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.math.BigDecimal;

/**
 *
 * @author Gemit
 */
public record Pelicula(int id, String titulo, String categoria, BigDecimal alquilerDiario,
                       String director, BigDecimal coste) {
}
