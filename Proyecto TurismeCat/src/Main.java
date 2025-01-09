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