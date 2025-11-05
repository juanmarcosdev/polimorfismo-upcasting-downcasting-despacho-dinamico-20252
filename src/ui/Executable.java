package ui;

import model.*;
import java.util.Scanner;
import java.util.ArrayList;

public class Executable {

    private Scanner reader;



    public Executable() {
        reader = new Scanner(System.in);
    }

    public void run() {

        // POLIMORFISMO Y DESPACHO DINAMICO
        // POlimorfismo : la capacidad de invocar el mismo metodo sobre referencias de un tipo comun
        // y en tiempo de ejecucion cada objeto responde con su propia implementacion
        // permite codigo flexible y extensible
        // permite tratar objetos de distintas subclases como instancias de su supertipo
        // difiere la eleccion del metodo concreto al tiempo de ejecucion

        //Upcasting
        Animal animalito = new Perro(); //esta es la referencia del supertipo
        System.out.println(animalito.hacerSonido()); // ladra, despacho dinamico
       

        //Mas upcasting
        Perro miPerrito = new Perro();
        Animal miAnimal = miPerrito;

        // Esto es posible , llama el metodo comer de la superclase
        System.out.println(miAnimal.comer());

        // miAnimal no puede llamar al metodo ladrar porque en su vision esta oculto no lo alcanza
        // System.out.println(miAnimal.ladrarDuro()); // error de compilacion

        
    }

    public static void main(String[] args) {

        Executable mainApp = new Executable();
        mainApp.run();

    }

}