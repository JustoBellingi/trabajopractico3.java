/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica3;

/**
 *
 * @author Administrador
 */
public class practica3ej4 {
    public static void main(String[] args) {
        Gallina gall1 = new Gallina("Gallina1");
        Gallina gall2 = new Gallina("Gallina2");

        gall1.ponerHuevo();
        gall1.ponerHuevo();
        gall1.envejecer();

        gall2.ponerHuevo();
        gall2.envejecer();
        gall2.envejecer();

        gall1.mostrarEstado();
        gall2.mostrarEstado();
    }
}

class Gallina {
    String idGallina;
    int edad;
    int huevosPuestos;

    public Gallina(String idGallina) {
        this.idGallina = idGallina;
        this.edad = 0;
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() {
        huevosPuestos++;
    }

    public void envejecer() {
        edad++;
    }

    public void mostrarEstado() {
        System.out.println("ID: " + idGallina + " | Edad: " + edad + " años | Huevos: " + huevosPuestos);
    }
}
