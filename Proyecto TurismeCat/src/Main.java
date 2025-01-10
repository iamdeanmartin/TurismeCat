import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /**Variables String*/
        String nombre = "";

        /**Variables Numéricas*/
        int opcion;

        /**Variable Boleana*/
        boolean opcionValida = false;

        /**Inicio Programa*/
        System.out.println("Escoja el idioma que le corresponda / " +
                "Choose the language that corresponds to you (1-4):\n1.Catalán/Catalan...\n2.Español/Spanish...\n3.Inglés/English...\n4.Salir...");

        while (!opcionValida) {

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Benvingut a TurismeCat. Introdueix el teu nom...");
                    nombre = scanner.nextLine();

                    /**Llamada metodos*/
                    MenuPrincipalCatalan(nombre);
                    /**Cerrada Metodos*/

                    opcionValida = true;
                    break;
                case 2:

                    System.out.println("Bienvenido a TurismeCat. Introduce tu nombre por favor...");
                    nombre = scanner.nextLine();

                    /**LLamada métodos*/
                    MenuPrincipal(nombre);
                    /**Cerrada Métodos*/

                    opcionValida = true;
                    break;
                case 3:

                    System.out.println("Welcome to TurismeCat. Please enter your name...");
                    nombre = scanner.nextLine();

                    /**LLamada Metodos*/
                    InitialMenu(nombre);
                    /**Cerrada Metodos*/

                    opcionValida = true;
                    break;
                case 4:

                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;
                default:

                    System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
            }
        }
    }

