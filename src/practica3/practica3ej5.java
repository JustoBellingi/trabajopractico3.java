/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica3;

/**
 *
 * @author Administrador
 */
public class practica3ej5 {
    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial("Explorer", 50);
        nave.despegar();
        nave.avanzar(30);
        nave.recargarCombustible(40); 
        nave.avanzar(20); 
        nave.mostrarEstado();
    }
}

class NaveEspacial {
    String nombre;
    double combustible;
    final double MAX_COMBUSTIBLE = 100;

    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }

    public void despegar() {
        System.out.println(nombre + " ha despegado.");
    }

    public void avanzar(double distancia) {
        double consumo = distancia * 1.5;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " ha avanzado " + distancia + " km.");
        } else {
            System.out.println("Combustible insuficiente para avanzar.");
        }
    }

    public void recargarCombustible(double cantidad) {
        if (combustible + cantidad <= MAX_COMBUSTIBLE) {
            combustible += cantidad;
            System.out.println("Combustible recargado: " + cantidad);
        } else {
            System.out.println("No se puede recargar tanto combustible, se superaría el máximo.");
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre + " | Combustible: " + combustible);
    }
}
