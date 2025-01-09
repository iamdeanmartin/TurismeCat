public static void RecomendacionVehiculo() { /**Metodo en Español*/

    Scanner scanner = new Scanner(System.in);

    /**Variables Numéricas*/
    int opcion;
    double[] precioBase = {4.06, 4.12, 4.27, 4.39, 4.40, 4.54, 4.67, 4.71, 4.82, 4.95, 5.00};
    int indiceElegido;
    int extraComfort = 9;
    int extraEco = 7;
    int extraXL = 15;
    int extraPremium = 20;
    int extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double extraSeleccionado;
    double total;

    /**Variables String*/
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String confirmacion;

    /**Variable Boleana*/
    boolean confirmado = false;
    boolean extraNoche = HoraActual(); /**En esta línea se hace la llamada a la introducción de la hora del servicio.*/

    Random random = new Random();

    System.out.println();

    System.out.println("Escoge con qué vehículo quieres viajar (1-5):");

    while (!confirmado) {

        /**Reinicia el total cada vez que el usuario tenga que hacer una nueva elección*/
        total = 0;
        opcion = 0;
        extraSeleccionado = 0;

        double precioBaseAleatorio = precioBase[random.nextInt(precioBase.length)];

        double precioComfort = Math.round((precioBaseAleatorio + extraComfort) * 100.0) / 100.0;
        double precioEco = Math.round((precioBaseAleatorio + extraEco) * 100.0) / 100.0;
        double precioXL = Math.round((precioBaseAleatorio + extraXL) * 100.0) / 100.0;
        double precioPremium = Math.round((precioBaseAleatorio + extraPremium) * 100.0) / 100.0;
        double precioInclusivo = Math.round((precioBaseAleatorio + extraInclusivo) * 100.0) / 100.0;

        System.out.println("1. Comfort " + (precioComfort) + "$");
        System.out.println("2. Eco " + (precioEco) + "$");
        System.out.println("3. XL (Con capacidad máxima para 8 personas) " + (precioXL) + "$");
        System.out.println("4. Premium " + (precioPremium) + "$");
        System.out.println("5. Inclusivo (Habilitado para gente con movilidad reducida) " + (precioInclusivo) + "$");

        while (opcion < 1 || opcion > 5) {
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opción no válida. Intenta de nuevo...");
            }
        }

        scanner.nextLine();

        indiceElegido = opcion - 1;

        switch (indiceElegido) {
            case 0:
                extraSeleccionado = extraComfort;
                break;
            case 1:
                extraSeleccionado = extraEco;
                break;
            case 2:
                extraSeleccionado = extraXL;
                break;
            case 3:
                extraSeleccionado = extraPremium;
                break;
            case 4:
                extraSeleccionado = extraInclusivo;
                break;
        }

        /**Si es de noche, agregar el extra por nocturnidad*/
        if (extraNoche) {
            total += plusNocturnidad;
        }

        /**Agregar el precio base y el precio del extra seleccionado*/
        total += precioBaseAleatorio;
        total += extraSeleccionado;

        /**Redondeamos a dos decimales sin usar métodos ni clases no permitidas.*/
        total = Math.round(total * 100.0) / 100.0;

        /**Mostrar el desglose del precio*/
        if (extraNoche) {
            System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                    "\nPrecio Base.......... " + precioBaseAleatorio + "$" +
                    "\nPrecio opción.......... " + extraSeleccionado + "$" +
                    "\nPrecio Nocturnidad.......... " + plusNocturnidad + "$" +
                    "\nTotal.......... " + total + "$");
        } else {
            System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                    "\nPrecio Base.......... " + precioBaseAleatorio + "$" +
                    "\nPrecio opción.......... " + extraSeleccionado + "$" +
                    "\nTotal.......... " + total + "$");
        }

        /**Preguntar si el usuario está seguro*/
        System.out.println("¿Estás seguro/a de tu elección? (si/no): ");

        while (!confirmado) {
            confirmacion = scanner.nextLine();
            if (confirmacion.equalsIgnoreCase("si")) {
                confirmado = true;
            } else if (confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Has cancelado la elección. Elige nuevamente...");
                break;  /**Si cancela, vuelve a comenzar el ciclo y reinicia el total*/
            } else {
                System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar...");
            }
        }
    }
}