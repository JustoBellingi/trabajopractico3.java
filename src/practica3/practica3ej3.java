/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica3;

/**
 *
 * @author Administrador
 */
public class practica3ej3 {
    public static void main(String[] args) {
        Libro libro = new Libro("2025", "Lionel Messi", 1987);
        libro.setAñoPublicacion(1400); // Inválido
        libro.setAñoPublicacion(2020); // Válido

        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
        System.out.println("Año de Publicación: " + libro.getAñoPublicacion());
    }
}

class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;

    public Libro(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAñoPublicacion(añoPublicacion); // Validación al crear
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int año) {
        if (año >= 1450 && año <= 2025) {
            this.añoPublicacion = año;
        } else {
            System.out.println("Año de publicación inválido: " + año);
        }
    }
}
