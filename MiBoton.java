/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.streaming;

import javax.swing.JButton;
import java.awt.Color;
/**
 *
 * @author Alejandro
 */

/**
 * <h2>MiBoton</h2>
 * <p>
 * Clase personalizada que hereda de {@link javax.swing.JButton}
 * Este boton tiene por defecto un color de fondo oscuro y texto claro,
 * de modo que sirve como boton estandar para toda la aplicacion
 * </p>
 *
 * <p><b>Este comentario solo aparece en la pagina de la clase,
 * no en la pagina de resumen del Javadoc</b></p>
 */
public class MiBoton extends JButton {
    /**
     * <p>
     * Constructor del boton personalizado 
     * Establece automaticamente un estilo visual propio de la aplicacion
     * </p>
     *
     * @param texto Texto que se mostrara en el boton
     */
    public MiBoton(String texto) {
        super(texto);

        setBackground(new Color(40, 40, 40));
        setForeground(Color.WHITE);
        setFocusPainted(false);
    }

    /**
     * <p>
     * Cambia el texto del boton
     * </p>
     *
     * @param nuevoTexto Texto nuevo a mostrar
     */
    public void cambiarTexto(String nuevoTexto) {
        this.setText(nuevoTexto);
    }

    /**
     * <p>
     * Devuelve el texto actual del boton
     * </p>
     *
     * @return Texto mostrado actualmente
     */
    public String obtenerTexto() {
        return getText();
    }
}
