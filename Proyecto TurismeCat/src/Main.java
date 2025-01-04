import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }
    //Metodo Menu Principal en Catalán
    public static void MenuPrincipalCatalan(String nom) { //Metodo en Catalán

        Scanner scanner = new Scanner(System.in);

        //Inicio Variable
        int opcion = 0;
        //Final Variables
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Trieu l'opció desitjada entre les disponibles (1-4):\n1. Viatge planejat...\n" +
                    "2. Necessito recomanació... \n3. Retrocedir...\n4. Sortir... ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:

                    PuntOrigenDesti(nom);
                    System.out.println();
                    HoraActualCatala();
                    System.out.println();
                    RecomenacioVehicle(nom);
                    System.out.println();
                    EleccioRider(nom);
                    System.out.println();
                    MissatgeAcomiadament(nom);
                    opcionValida = true; //Valid option selected, exit loop
                    break;

                    case 2:

                        PuntRecomenacioDesti(nom);
                        System.out.println();
                        HoraActualCatala();
                        System.out.println();
                        RecomenacioVehicle(nom);
                        System.out.println();
                        EleccioRider(nom);
                        System.out.println();
                        MissatgeAcomiadament(nom);
                        opcionValida = true; //Valid option selected, exit loop
                        break;

                    case 3:
                        // Add functionality for "Retrocedir" here if needed
                        opcionValida = true; // Assuming this is a valid option to exit the loop
                        break;

                case 4:

                        System.out.println("Moltes gràcies per haver treballat amb nosaltres, "+ nom +
                        ".\nEsperem poder tornar a oferir-vos els nostres serveis molt aviat...");
                        opcionValida = true; //Valid option selected, exit loop
                        break;

                    default:
                        System.out.println("Opció no vàlida. Si us plau. trieu una opció vàlida.");
                        break;
            }
        }
    }

//He creado aquí los metodos para que no salgan errores aunq esten vacios.
    public static void PuntOrigenDesti(String nombre) {
        //Metodo en Catalan
    }
    public static void HoraActualCatala() {
        //Metodo en Catalan
    }
    public static void RecomenacioVehicle(String nombre) {
        //Metodo en Catalan
    }
    public static void EleccioRider(String nombre) {
        //Metodo en Catalan
    }
    public static void MissatgeAcomiadament(String nombre) {
        //Metodo en Catalan
    }
    public static void PuntRecomenacioDesti(String nombre) {
        //Metodo en Catalan
    }
}

