package ejercicio03;

public class TestAutomovil {
    public static void main(String[] args) {
        Automovil coche = new Automovil("Seat", "Ibiza", 2020);
        coche.mostrarInformacion();

        try {
            coche.setAnio(1850);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(coche);

        System.out.println("Año del primer automovil: " + Automovil.ANIO_PRIMER_AUTOMOVIL);
    }
}
