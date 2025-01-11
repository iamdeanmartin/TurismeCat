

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

    /**
     * METODO. 1
     */
    public static void MenuPrincipal(String nombre) { /**Metodo en Español*/

        Scanner scanner = new Scanner(System.in);
        /**Variable Numérica*/
        int opcion;

        /**Variable Boleana*/
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Elija la opción deseada entre las disponibles (1-4):\n1.Viaje Planeado..." +
                    "\n2.Necesito recomendación...\n3.Salir...");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    PuntoOrigenDestino();
                    System.out.println();
                    RecomendacionVehiculo();
                    System.out.println();
                    EleccionRiders();
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true; /**Cuando el valor es correcto actua como salida.*/
                    break;

                case 2:

                    PuntoRecomendacionDestino(nombre);
                    System.out.println();
                    RecomendacionVehiculo();
                    System.out.println();
                    EleccionRiders();
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;

                case 3:

                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;
                
                 default:

                    System.out.println("¡¡ERROR!! Por favor, elige una opción válida...");
                    break;
            }
        }
    }
  
  /**Metodo Menu principal en catalan*/
public static void MenuPrincipalCatalan(String nombre) { /**Metodo en Catalán*/

    Scanner scanner = new Scanner(System.in);

    /**Variable Numérica*/
    int opcion;

    /**Variable Boleana*/
    boolean opcionValida = false;

    while (!opcionValida) {

        System.out.println("Trieu l'opció desitjada entre les disponibles (1-4):\n1.Viatge planejat...\n" +
                "2.Necessito recomanació... \n3.Sortir...  ");

        opcion = scanner.nextInt();

        switch (opcion) {

            case 1:

                PuntOrigenDesti();
                System.out.println();
                RecomenacioVehicle();
                System.out.println();
                EleccioRider();
                System.out.println();
                MissatgeAcomiadament(nombre);
                opcionValida = true;
                break;

            case 2:
                PuntRecomendacioDesti(nombre);
                System.out.println();
                RecomenacioVehicle();
                System.out.println();
                EleccioRider();
                System.out.println();
                MissatgeAcomiadament(nombre);
                opcionValida = true;
                break;

            case 3:

                MissatgeAcomiadament(nombre);
                opcionValida = true;
                break;

            default:

                System.out.println("¡¡ERROR!! Si us plau, trieu una opció vàlida...");
                break;
        }
    }
}


public static void InitialMenu(String nombre) { /**Metodo en inglés*/

        Scanner scanner = new Scanner(System.in);
  
        /**Variable Numérica*/
        int opcion;

         /**Variable Boleana*/
        boolean validOption = false;

        while (!validOption) {

            System.out.println("Choose the desired option from the available ones (1-4):\n1.Planned Trip...\n" +
                    "2.I need a recommendation... \n3.Exit...");
          
           opcion = scanner.nextInt();

            switch (opcion) {
                
                  case 1:

                    OriginPointDestination();
                    System.out.println();
                    vehicleRecomendation();
                    System.out.println();
                    RiderChoice();
                    System.out.println();
                    MessageFarewell(nombre);
                    validOption = true;
                 break;
                
                      case 2:

                    RecomendationDestinationPoint(nombre);
                    System.out.println();
                    vehicleRecomendation();
                    System.out.println();
                    RiderChoice();
                    System.out.println();
                    MessageFarewell(nombre);
                    validOption = true;
                break;
                
                       case 3:

                    MessageFarewell(nombre);
                    validOption = true;
                break;
                
                default:

                    System.out.println("¡¡ERROR!! Please choose a valid option...");
                    break;
            }
        }
    }


