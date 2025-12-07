/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.streaming;

import com.mycompany.streaming.Cliente.tipoCliente;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Alejandro
 */
public class Streaming {
    private static List<Pelicula> peliculas = new ArrayList<>();
    private static List<Serie> series = new ArrayList<>();

    public static void main(String[] args) {
        iniciarPrograma();
        new Inicio().setVisible(true);
    }
    
    public static List<Serie> getSeries() {
        return series;
    }
    
    public static List<Pelicula> getPeliculas() {
        return peliculas;
    }

    public static void iniciarPrograma() {

        Serie s1 = new Serie(1, "Breaking Bad", 5,
                new int[]{7, 13, 13, 13, 16},
                new int[]{47, 48, 50, 45, 55});
        s1.setImagen("C:/Users/Alejandro/Documents/NetBeansProjects/Streaming/src/main/resources/imagenes/breakingbad.jpg");
        series.add(s1);
        
        Serie s2 = new Serie(2, "Stranger Things", 4,
                new int[]{8, 9, 8, 8},
                new int[]{50, 52, 55, 53});
        s2.setImagen("C:/Users/Alejandro/Documents/NetBeansProjects/Streaming/src/main/resources/imagenes/strangerthings.jpg");
        series.add(s2);

        Pelicula p1 = new Pelicula(1, "Inception", 148);
        p1.setImagen("C:/Users/Alejandro/Documents/NetBeansProjects/Streaming/src/main/resources/imagenes/inception.jpg");
        peliculas.add(p1);

        Pelicula p2 = new Pelicula(2, "Avatar", 162);
        p2.setImagen("C:/Users/Alejandro/Documents/NetBeansProjects/Streaming/src/main/resources/imagenes/avatar.jpg");
        peliculas.add(p2);

        Cliente c1 = new Cliente(3, "Maria", 28, tipoCliente.PREMIUM);

        Actor a1 = new Actor(4, "Leonardo DiCaprio", 49);
        
        java.awt.EventQueue.invokeLater(() -> new Inicio().setVisible(true));

        mostrarMenu(s1, p1, c1, a1);
    }

    public static void mostrarMenu(Serie s, Pelicula p, Cliente c, Actor a) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n¿Que deseas ver?");
            System.out.println("1. Serie");
            System.out.println("2. Pelicula");
            System.out.println("3. Cliente");
            System.out.println("4. Actor");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> s.mostrarDatos();
                case 2 -> p.mostrarDatos();
                case 3 -> c.mostrarDatos();
                case 4 -> a.mostrarDatos();
            }

            if (opcion >= 1 && opcion <= 4) {
                new Inicio().setVisible(true);
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado");
    }
}
