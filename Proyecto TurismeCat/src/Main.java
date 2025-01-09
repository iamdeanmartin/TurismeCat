public static void RecomendacionVehiculo() { // Metodo en Español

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
    double total = 0;

    // Variables String
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String Confirmacion = "";

    // Variable Boleana
    boolean confirmado = false;

    boolean extraNoche = HoraActual(); // En esta línea se hace la llamada a la introducción de la hora del servicio.

    System.out.println();

    System.out.println("Escoge con qué vehículo quieres viajar (1-5):");

    while (!confirmado) {

        // Reinicia el total cada vez que el usuario tenga que hacer una nueva elección
        total = 0;
        opcion = 0;
        extraSeleccionado = 0;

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

        scanner.nextLine();  // Limpiar el buffer de entrada

        indiceElegido = opcion - 1;  // El índice elegido por el usuario

        // Asignar el precio del vehículo seleccionado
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

        // Si es de noche, agregar el extra por nocturnidad
        if (extraNoche) {
            total += plusNocturnidad;
        }

        // Agregar el precio base y el precio del extra seleccionado
        total += precioBase;
        total += extraSeleccionado;

        //Redondeamos a dos decimales sin usar métodos ni clases no permitidas.
        total = Math.round(total * 100.0) / 100.0;

        // Mostrar el desglose del precio
        if (extraNoche) {
            System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                    "\nPrecio Base.......... " + precioBase + "$" +
                    "\nPrecio opción.......... " + extraSeleccionado + "$" +
                    "\nPrecio Nocturnidad.......... " + plusNocturnidad + "$" +
                    "\nTotal.......... " + total + "$");
        } else {
            System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                    "\nPrecio Base.......... " + precioBase + "$" +
                    "\nPrecio opción.......... " + extraSeleccionado + "$" +
                    "\nTotal.......... " + total + "$");
        }

        // Preguntar si el usuario está seguro
        System.out.println("¿Estás seguro/a de tu elección? (si/no): ");
        confirmado = false;  // Reiniciar la confirmación para la siguiente elección

        while (!confirmado) {
            Confirmacion = scanner.nextLine();
            if (Confirmacion.equalsIgnoreCase("si")) {
                confirmado = true;
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Has cancelado la elección. Elige nuevamente...");
                break;  // Si cancela, vuelve a comenzar el ciclo y reinicia el total
            } else {
                System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar...");
            }
        }
    }
}