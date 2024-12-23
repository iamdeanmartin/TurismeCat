import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Variables String
        String nombre = "";
        String idioma = "";
        String nom = "";
        String name = "";

        //Variable Boleana
        boolean extraNoche = false;

        //Variables Numéricas
        int precioBase = 0; //Hemos de preguntar donde deberemos poner esta variables para calcularlo y que luego sea usado.
        int opcion = 0;

        //Variable Boleana
        boolean OpcionValida = false;

        //Inicio Programa
        System.out.println("Escoja el idioma que le corresponda / " +
                "Choose the language that corresponds to you (1-4):\n1.Catalán/Catalan...\n2.Español/Spanish...\n3.Inglés/English...\n4.Salir...");
        while (!OpcionValida) {

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.print("Benvingut a TurismeCat. Introdueix el teu nom...");
                    nom = scanner.nextLine();

                    //Llamada metodos
                    MenuPrincipalCatalan(nom, extraNoche);
                    //Cerrada Metodos

                    OpcionValida = true;
                    break;
                case 2:

                    System.out.println("Bienvenido a TurismeCat. Introduce tu nombre por favor...");
                    nombre = scanner.nextLine();

                    //Lamada métodos
                    MenuPrincipal(nombre, extraNoche);
                    //Cerrada Métodos

                    OpcionValida = true;
                    break;
                case 3:

                    System.out.println("Welcome to TurismeCat. Please enter your name...");
                    name = scanner.nextLine();

                    //Lamada Metodos
                    InitialMenu(name, extraNoche);
                    //Cerrada Métodos

                    OpcionValida = true;
                    break;
                case 4:

                    MensajeDespedida(nombre);
                    OpcionValida = true;
                    break;
                default:

                    System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
            }
        }
    }

    //He creado aquí los metodos para que no salgan errores aunq esten vacios.
    public static void MenuPrincipal(String nombre, boolean extraNoche) {
        //Metodo en Español
    }

    public static void MenuPrincipalCatalan(String nom, boolean extraNoche) {
        //Metodo en Catalan
    }

    public static void InitialMenu(String name, boolean extraNoche) {
        //Metodo en Inglés
    }


    public static void MensajeDespedida(String nombre) {
        //Metodo en Español
    }
}