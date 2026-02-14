package actividad;


// clase Auto será nuestra plantilla para crear objetos de tipo Auto, con sus atributos y métodos
public class Auto {

    //Atributos -----> caracteristicas del auto
    String marca;
    String modelo;
    String color;

    // Metodos -----> acciones o comportamientos del auto

    public String encendido(){
        return "El auto " + marca + " de modelo " + modelo + " se encenderá.";
    }

    public String apagado(){
        return "El auto " + marca + " de modelo " + modelo + " se apagará.";
    }

    public String acelerar(){
        return "El auto " + marca + " de modelo " + modelo + " está acelerando.";
    }
    public String mostrarInformacion(){
        return "\n Su marca: " + marca + "\n Modelo: " + modelo + "\n Color: " + color;
    }
}

