//METODO. 4
public static void RecomenacioVehicle() { // En Catalán
    Scanner scanner = new Scanner(System.in);
    //Variables Numéricas
    int opcion = 0;
    double precioBase = 0; //De nuevo hemos de mirar como hacer para calcular esto
    int indiceElegido = 0;
    double extraComfort = 9;
    double extraEco = 7;
    double extraXL = 15;
    double extraPremium = 20;
    double extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double extraSeleccionado = 0; //Aquí según lo elegido se le agrega a la variable un valor para luego la muestra de información por pantalla.
    double total = 0; //Se almacena la totalidad del precio

    //Variable String
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String Confirmacion = "";

    //Variable boleana
    boolean confirmado = false;
    boolean extraNoche = HoraActualCatala();

    System.out.println();

    System.out.println("Escull amb quin vehicle vols viatjar (1-5):");

    while (!confirmado) { // Hay que saber como hacer para que en el preciovehiculo se conecte el precio base segun kilometros de gasto y gasolina y despues meterle la variable de subida de precio por cada opcion.

        total = 0;
        opcion = 0;
        extraSeleccionado = 0;

        System.out.println("1. Comfort " + (precioBase + extraComfort) + "$");
        System.out.println("2. Eco " + (precioBase + extraEco) + "$");
        System.out.println("3. XL (Amb capacitat màxima per a 8 persones) " + (precioBase + extraXL) + "$");
        System.out.println("4. Premium " + (precioBase + extraPremium) + "$");
        System.out.println("5. Inclusiu (Habilitat per a persones amb mobilitat reduïda) " + (precioBase + extraInclusivo) + "$");


        while (opcion < 1 || opcion > 5) { // Validación para asegurar que el usuario elige una opción válida
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opció no vàlida. Torna-ho a intentar...");
            }
        }

        scanner.nextLine(); //Hemos de mirar como hacer para que el buffer se siga limpiando pero no haga un salto de linea

        indiceElegido = opcion - 1;

        switch (indiceElegido) { //Esto muestra el precio de cada opición cuando el usuario ya ha elegido vehículo.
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

        if (extraNoche) { //Si hay extraNoche se muestra con un mensaje extra.
            indiceElegido = opcion - 1;
            System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBase +
                    "$\nPreu opció.......... " + extraSeleccionado + "$\nPreu Nocturnitat.......... " + plusNocturnidad+
                    "$\n Total.......... "+total+"$");
        }
        else {
            indiceElegido = opcion - 1;
            System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBase +
                    "$\nPreu opció.......... " + extraSeleccionado + "$\n Total.......... "+total+"$");

        }

        // El usuario confirma que sigue queriendo dicha opción.
        System.out.println("Estàs segur/a de la teva elecció? (si/no): ");
        while (!confirmado) {
            Confirmacion = scanner.nextLine();
            if (Confirmacion.equalsIgnoreCase("si")) { //Esta propiedad permite que la lectura de la palabra siempre sea correcta.
                confirmado = true;
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Has cancel·lat l'elecció. Torna a escollir...");
                break;
            } else {
                System.out.println("Si us plau, escriu 'si' per confirmar o 'no' per cancel·lar...");
            }
        }
    }
}