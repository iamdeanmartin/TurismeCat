//Metodo enn ingles
public static void vehicleRecomendation(String name) {
    Scanner scanner = new Scanner(System.in);
    // Inicio Variables
    int opcion = 0;
    int precioBase = 0; //De nuevo hemos de mirar como hacer para calcular esto
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    int indiceElegido = 0;
    boolean confirmado = false;
    String Confirmacion = "";

    //Variables de extras
    int extraComfort = 9;
    int extraEco = 7;
    int extraXL = 15;
    int extraPremium = 20;
    int extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double extraSeleccionado = 0; //Aquí según lo elegido se le agrega a la variable un valor para luego la muestra de información por pantalla.
    // Fin Variables

    // Inicio Metodo
    System.out.println("Please " + name + ", choose the vehicle you want to travel with (1-5):");
    while (!confirmado) {
        //Hay que ver como hacer para en el precio del vehiculo meter la variable de incremento de nocturnidad para cuando lo hay.
        //Hay que saber como hacer para que en el preciovehiculo se conecte el precio base segun kilometros de gasto y gasolina y despues meterle la variable de subida de precio por cada opcion.
        System.out.println("1. Comfort " + (precioBase + extraComfort) + "$");
        System.out.println("2. Eco " + (precioBase + extraEco) + "$");
        System.out.println("3. XL (With maximum capacity for 8 people) " + (precioBase + extraXL) + "$");
        System.out.println("4. Premium " + (precioBase + extraPremium) + "$");
        System.out.println("5. Inclusive (Accessible for people with reduced mobility) " + (precioBase + extraInclusivo) + "$");

        // Validación para asegurar que el usuario elige una opción válida
        while (opcion < 1 || opcion > 5) {
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.nextLine(); // Limpiamos el buffer para que el programa funcione correctamente después de leer un número
        //Hemos de mirar como hacer para que el buffer se siga limpiando pero no haga un salto de linea

        indiceElegido = opcion - 1;

        switch (indiceElegido) {
            case 0: // Comfort
                extraSeleccionado = extraComfort;
                break;
            case 1: // Eco
                extraSeleccionado = extraEco;
                break;
            case 2: // XL
                extraSeleccionado = extraXL;
                break;
            case 3: // Premium
                extraSeleccionado = extraPremium;
                break;
            case 4: // Inclusivo
                extraSeleccionado = extraInclusivo;
                break;
        }

        // Aquí simplemente se accede al vehículo correspondiente por el índice
        indiceElegido = opcion - 1; // El índice del array comienza en 0, por eso restamos 1 a la opción
        System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido] + "\nBase price.......... " + precioBase + "\nOption price.......... " + extraSeleccionado + "\n+ Night surcharge.......... " + plusNocturnidad);

        // Confirmación de la elección
        System.out.println("Are you sure about your choice? (yes/no): ");

        while (!confirmado) { //Nos aseguramos que la opción escogida es la deseada.
            Confirmacion = scanner.nextLine();
            if (Confirmacion.equalsIgnoreCase("yes")) { // Si escribe mayúsculas o minúsculas da igual
                confirmado = true;
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("You have canceled your choice. Please choose again.");
                break;
            } else { // En el caso de que no se ingrese 'si' o 'no', se repite la confirmación
                System.out.println("Please, type 'yes' to confirm or 'no' to cancel.");
            }
        }
    }
// Fin Metodo
}