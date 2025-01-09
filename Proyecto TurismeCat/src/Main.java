public static void vehicleRecomendation() {  //Metodo en ingles
    Scanner scanner = new Scanner(System.in);

    // Variables Numéricas
    int opcion = 0;
    int indiceElegido = 0;
    int precioBase = 0;
    int extraComfort = 9;
    int extraEco = 7;
    int extraXL = 15;
    int extraPremium = 20;
    int extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double total = 0;
    double extraSeleccionado = 0;

    // Variables String
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String Confirmacion = "";

    // Variable boleana
    boolean confirmado = false;
    boolean extraNoche = ActualTime();

    System.out.println("Choose the vehicle you want to travel with (1-5):");

    while (!confirmado) {

        total = 0;
        opcion = 0;
        extraSeleccionado = 0;

        System.out.println("1. Comfort " + (precioBase + extraComfort) + "$");
        System.out.println("2. Eco " + (precioBase + extraEco) + "$");
        System.out.println("3. XL (With maximum capacity for 8 people) " + (precioBase + extraXL) + "$");
        System.out.println("4. Premium " + (precioBase + extraPremium) + "$");
        System.out.println("5. Inclusive (Accessible for people with reduced mobility) " + (precioBase + extraInclusivo) + "$");

        while (opcion < 1 || opcion > 5) {
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Invalid option. Please try again...");
            }
        }

        scanner.nextLine();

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

        if (extraNoche) {
            total += plusNocturnidad;
        }

        total += precioBase;
        total += extraSeleccionado;

        total = Math.round(total * 100.0) / 100.0;

        if (extraNoche) {
            indiceElegido = opcion - 1;

            System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                    + "\nBase price.......... " + precioBase + "$\nOption price.......... "
                    + extraSeleccionado + "$\nNight surcharge.......... " + plusNocturnidad + "$\nTotal.......... "+ total +"$");
        }
        else {
            indiceElegido = opcion - 1;

            System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                    + "\nBase price.......... " + precioBase + "$\nOption price.......... "
                    + extraSeleccionado + "$\nTotal.......... "+ total +"$");

        }

        System.out.println("Are you sure about your choice? (yes/no): ");

        while (!confirmado) {
            Confirmacion = scanner.nextLine();
            if (Confirmacion.equalsIgnoreCase("yes")) {
                confirmado = true;
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("You have canceled your choice. Please choose again...");
                break;
            } else {
                System.out.println("Please, type 'yes' to confirm or 'no' to cancel...");
            }
        }
    }
}