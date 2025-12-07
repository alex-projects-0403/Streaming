/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.streaming;

/**
 *
 * @author Alejandro
 */
public interface Identificador {
    /**
     * <p>Metodo por defecto que muestra el ID del objeto</p>
     */
    default void mostrarID(int id) {
        System.out.println("ID: " + id);
    }
}
