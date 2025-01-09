/**METODO. 1*/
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
