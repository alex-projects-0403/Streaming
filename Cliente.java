/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.streaming;

/**
 *
 * @author Alejandro
 */

/**
 * <h2>Clase Cliente</h2>
 * <p>Representa un cliente de la plataforma</p>
 */
public class Cliente extends Persona implements Identificador {
    private int id;
    private tipoCliente tipo;
    private String imagen;
    
    public enum tipoCliente {
        ANUNCIOS,
        BASICO,
        PREMIUM
    }

    public Cliente(int id, String nombre, int edad, tipoCliente tipo) {
        super(nombre, edad);
        this.id = id;
        this.tipo = tipo;
    }

    public void mostrarDatos() {
        System.out.println("---- CLIENTE ----");
        mostrarID(id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo: " + tipo);
        this.imagen = "";
    }
    
    public String getImagen() {
        return imagen;
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
