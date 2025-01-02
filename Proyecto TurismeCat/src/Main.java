import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }
    //Metodo Menu Principal
    public static void MenuPrincipal(String nombre) {
        Scanner scanner = new Scanner(System.in);
        //Inicio Variables
        int opcion = 0;
        //Final Variables
        boolean opcionValida = false;

        while (!opcionValida) {
            System.out.println("Elija la opción deseada entre las disponibles (1-4):\n1. Viaje Planeado...\n2. Necesito recomendación...\n3. Retroceder...\n4. Salir...");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    PuntoOrigenDestino(nombre);
                    System.out.println();
                    HoraActual();
                    System.out.println();
                    RecomendacionVehiculo(nombre);
                    System.out.println();
                    EleccionRiders(nombre);
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true; // Exit the loop once a valid option is chosen
                    break;

                case 2:
                    PuntoRecomendacionDestino(nombre);
                    System.out.println();
                    HoraActual();
                    System.out.println();
                    RecomendacionVehiculo(nombre);
                    System.out.println();
                    EleccionRiders(nombre);
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true; // Exit the loop once a valid option is chosen
                    break;

                case 3:
                    // You can add functionality for the "Retroceder" option here
                    // For now, just break out of the loop
                    opcionValida = true;
                    break;

                case 4:
                    System.out.println("Muchísimas gracias por haber trabajado con nosotros " + nombre + ".\nEsperamos volver a proporcionarle nuestros servicios muy pronto...");
                    opcionValida = true; // Exit the loop once the user chooses to exit
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, elija una opción válida.");
                    break;
            }
        }
    }

    //He creado aquí los metodos para que no salgan errores aunq esten vacios.
    public static void PuntoOrigenDestino(String nombre) {
        //Metodo en Español
    }
    public static void HoraActual() {
        //Metodo en Español
    }
    public static void RecomendacionVehiculo(String nombre) {
        //Metodo en Español
    }
    public static void EleccionRiders(String nombre) {
        //Metodo en Español
    }
    public static void MensajeDespedida(String nombre) {
        //Metodo en Español
    }
    public static void PuntoRecomendacionDestino(String nombre) {
        //Metodo en Español
    }
}