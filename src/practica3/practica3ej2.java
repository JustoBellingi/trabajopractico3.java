/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica3;

/**
 *
 * @author Administrador
 */
public class practica3ej2 {

    public static void main(String[] args) {
            Mascota mascota1 = new Mascota("Paco", "Perro", 7);
        System.out.println("Su INFO:");
        mascota1.mostrarInfo();
        mascota1.cumplirAnios();
        System.out.println("\n Ahora Paco tiene:");
        mascota1.mostrarInfo();
    }
}
class Mascota {
    String nombre;
    String especie;
    int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " años");
    }

    public void cumplirAnios() {
        edad++;
    }
}
