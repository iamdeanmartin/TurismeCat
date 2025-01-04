import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }
    //Metodo Menu Principal en Inglés
    public static void InitialMenu(String name) { //Metodo en Inglés
        Scanner scanner = new Scanner(System.in);
        //Variable Numérica
        int opcion = 0;
        //Variable Boleana
        boolean validOption = false;

        while (!validOption) {

            System.out.println("Choose the desired option from the available ones (1-4):\n1. Planned Trip... \n" +
                    "2. I need a recommendation... \n3. Go to back...\n4. Exit...");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    OriginPointDestination(name);
                    System.out.println();
                    ActualTime();
                    System.out.println();
                    vehicleRecomendation(name);
                    System.out.println();
                    RiderChoise(name);
                    System.out.println();
                    MessageFarewell(name);
                    validOption = true;
                    break;

                case 2:
                    RecomendationDestinationPoint(name);
                    System.out.println();
                    ActualTime();
                    System.out.println();
                    vehicleRecomendation(name);
                    System.out.println();
                    RiderChoise(name);
                    System.out.println();
                    MessageFarewell(name);
                    validOption = true;
                    break;

                case 3:

                    //METODO DE RETROCEDER

                    validOption = true;
                    break;

                case 4:
                    System.out.println("Thank you so much for working with us," + name +".\nWe hope to offer our services to you again very soon...");
                    validOption = true;
                    break;

                default:
                    System.out.println("Invalid option. Please choose a valid option (1-4).");
                    break;
            }
        }
    }

//He creado aquí los metodos para que no salgan errores aunq esten vacios.
    public static void OriginPointDestination(String name) {
        //Metodo en Inglés
    }
    public static void ActualTime() {
        //Metodo en Inglés
    }
    public static void vehicleRecomendation(String name) {
        //Metodo en Inglés
    }
    public static void RiderChoise(String name) {
        //Metodo en Inglés
    }
    public static void MessageFarewell(String name) {
        //Metodo en Inglés
    }
    public static void RecomendationDestinationPoint(String name) {
        //Metodo en Inglés
    }
}