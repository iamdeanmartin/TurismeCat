public static void RecomendacionVehiculo() { //Metodo en Español

    Scanner scanner = new Scanner(System.in);

    // Variables Numéricas
    int opcion = 0;
    int precioBase = 0;
    int indiceElegido = 0;
    int extraComfort = 9;
    int extraEco = 7;
    int extraXL = 15;
    int extraPremium = 20;
    int extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double extraSeleccionado = 0;

    //Variabes String
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String Confirmacion = "";

    //Variable Boleana
    boolean confirmado = false;


    System.out.println("Escoge con qué vehículo quieres viajar (1-5):");

    while (!confirmado) {

        System.out.println("1. Comfort " + (precioBase + extraComfort) + "$");
        System.out.println("2. Eco " + (precioBase + extraEco) + "$");
        System.out.println("3. XL (Con capacidad máxima para 8 personas) " + (precioBase + extraXL) + "$");
        System.out.println("4. Premium " + (precioBase + extraPremium) + "$");
        System.out.println("5. Inclusivo (Habilitado para gente con movilidad reducida) " + (precioBase + extraInclusivo) + "$");

        while (opcion < 1 || opcion > 5) {
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opción no válida. Intenta de nuevo...");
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


        indiceElegido = opcion - 1;

        System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] + "\nPrecio Base.......... "
                + precioBase + "\nPrecio opción.......... " + extraSeleccionado + "\n+ Precio Nocturnidad.......... " + plusNocturnidad);


        System.out.println("¿Estás seguro/a de tu elección? (si/no): ");

        while (!confirmado) {
            Confirmacion = scanner.nextLine();
            if (Confirmacion.equalsIgnoreCase("si")) {
                confirmado = true;
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Has cancelado la elección. Elige nuevamente...");
                break;
            } else {
                System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar...");
            }
        }
    }
}