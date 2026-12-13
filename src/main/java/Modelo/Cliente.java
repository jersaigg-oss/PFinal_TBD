/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;

/**
 *
 * @author Gemit
 */
public record Cliente(int id, String nombre, String apellido, String direccion,
                      LocalDate fechaRegistro, int idSucursal) {
}
