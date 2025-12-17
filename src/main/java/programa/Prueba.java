package programa;
import java.time.LocalDate;
import java.time.Month;

import modelo.Animal;
import modelo.Estado;
import modelo.Persona;

public class Prueba {
    public static void main(String[] args) {
        
        Animal animal1 = new Animal(LocalDate.of(2005, Month.APRIL, 15), "pedro", 500, "gato");
        Animal animal2 = new Animal(LocalDate.of(2008, Month.DECEMBER, 7), "Pepe", 700, "perro");

        Persona p1 = new Persona("Juan Carlos", 27);
        Persona p2 = new Persona("Jose", 22);

        // mostrar objetos con toString , aunque con poner el objeto
        // en un sout se llama al toString de forma implícita
        System.out.println(animal1.toString());
        System.out.println(animal2.toString());
        System.out.println(p1.toString());
        System.out.println(p2.toString());

        //Animal 3 = animal 2

        Animal animal3 = new Animal(animal2);

         // despertar animales
        p1.llamar(animal1);
        p1.llamar(animal2);
        p1.llamar(animal3);

        // jugar con animal 120 minutos
        p2.jugar(animal2, 120);

        // alimentar animal y mostrar nuevo peso
        p1.alimentar(animal1, 1000);
        System.out.println(animal1.getPeso());

        // jugar con animal mas minutos de lo permitido
        p1.jugar(animal1, 200);
        System.out.println(animal1.getPeso());

        // animales con fechas y pesos fuera de rango para forzar excepciones
        try {
            Animal animalExcepcion1 = new Animal(LocalDate.of(1900, Month.MARCH, 02), "shiro", 7000000, "gato");
            Animal animalExcepcion2 = new Animal(LocalDate.of(2026, Month.MARCH, 02), "shiro", -10, "gato");
        }catch(IllegalArgumentException iae){
            System.out.println("Has introducido algun dato incorrecto");
        }

        Estado[] Estados = Estado.values();
        for (int i = 0; i < Estados.length; i++) {
            System.out.println(Estados[i]);
        }
    }
}
