/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica3;

/**
 *
 * @author Administrador
 */
// Clase Estudiante
public class practica3ej1 {

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Justo", "Bellingi", "Programación", 6.5);
        System.out.println("Su INFO:");
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(0.8);
        estudiante1.bajarCalificacion(0.3);
        System.out.println("\n Su info post cambios:");
        estudiante1.mostrarInfo();
    }
}
class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion;

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
    }

    public void subirCalificacion(double puntos) {
        calificacion += puntos;
    }

    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
    }
}
