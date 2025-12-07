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
 * <h2>Clase Serie</h2>
 * <p>Representa una serie con temporadas, capitulos y su duracion</p>
 * <p>Este comentario solo aparece en la pagina de la clase</p>
 */
public class Serie extends Titulo implements Identificador {

    private int id;
    private int numeroTemporadas;
    private int[] capitulosPorTemporada;
    private int[] duracionEpisodios;
    private String imagen;

    public Serie(int id, String nombre, int numeroTemporadas, int[] capitulosPorTemporada, int[] duracionEpisodios) {
        super(nombre);
        this.id = id;
        this.numeroTemporadas = numeroTemporadas;
        this.capitulosPorTemporada = capitulosPorTemporada;
        this.duracionEpisodios = duracionEpisodios;
        this.imagen = "";
    }
    
    public int getNumeroTemporadas() {
        return numeroTemporadas; 
    }

    public int getDuracionTotal() {
        int total = 0;
        for (int dur : duracionEpisodios) total += dur;
        return total;
    }

    public void mostrarDatos() {
        System.out.println("---- SERIE ----");
        mostrarID(id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Temporadas: " + numeroTemporadas);
        System.out.println("Duración total: " + getDuracionTotal());
    }
    
    public String getImagen() {
        return imagen; 
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
