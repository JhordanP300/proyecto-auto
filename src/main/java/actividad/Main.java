package actividad;

public class Main {
    public static void main(String[] args) {
        System.out.println("Información de su auto: ");
        // instancia de la clase Auto, es decir, creamos un objeto de tipo Auto

        Auto auto1 = new Auto();
        auto1.marca = "Toyota";
        auto1.modelo = "Corolla";
        auto1.color = "Rojo";
        auto1.encendido();

        System.out.println(auto1.mostrarInformacion());
        System.out.println(auto1.encendido());

        Auto auto2 = new Auto();
        auto2.marca = "Honda";
        auto2.modelo = "Civic";
        auto2.color = "Azul";

        System.out.println(auto2.acelerar());

    }
}