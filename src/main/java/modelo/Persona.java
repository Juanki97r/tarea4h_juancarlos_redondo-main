package modelo;

public class Persona {
     private String nombre;
    private int edad;

    public Persona() {
    }

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String toString(){
        return "[Persona: Nombre "+ this.nombre+ " , Edad: " + this.edad+ "]";
    }
    
    // despierto al animal
    public void llamar(Animal animal){
        animal.despertar();
    }
    
    // le doy de comel
    public void alimentar(Animal animal , double cantidadGramos){
        animal.comer(cantidadGramos);
    }
    
    // el animal juega -> llamo a metodo jugar de animal
    public void jugar(Animal animal , int cantidadMinutos){
        
        try{
            animal.jugar(cantidadMinutos);
        }catch(IllegalArgumentException iae){
            System.out.println("Vas a jugar con el animal hasta cansarlo");
            animal.jugar(180);
        }
    }
}
