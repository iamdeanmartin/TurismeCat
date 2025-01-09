/**METODO. 4*/
public static void RecomenacioVehicle() { /** En Catalán*/
    Scanner scanner = new Scanner(System.in);

    /**Variables Numéricas*/
    double[] precioBase = {4.06, 4.12, 4.27, 4.39, 4.40, 4.54, 4.67, 4.71, 4.82, 4.95, 5.00};
    int opcion;
    int indiceElegido;
    double extraComfort = 9;
    double extraEco = 7;
    double extraXL = 15;
    double extraPremium = 20;
    double extraInclusivo = 12;
    double plusNocturnidad = 2.63;
    double extraSeleccionado; /**Aquí según lo elegido se le agrega a la variable un valor para luego la muestra de información por pantalla.*/
    double total; /**Se almacena la totalidad del precio*/

    /**Variable String*/
    String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
    String confirmacion;

    /**Variable boleana*/
    boolean confirmado = false;
    boolean extraNoche = HoraActualCatala();

    Random random = new Random(); /**Permite generar números aleatorios*/

    System.out.println();

    System.out.println("Escull amb quin vehicle vols viatjar (1-5):");

    while (!confirmado) {

        total = 0;
        opcion = 0;
        extraSeleccionado = 0;

        double precioBaseAleatorio = precioBase[random.nextInt(precioBase.length)]; /**Necesitamos esta linea para que se
         agregue un valor aleatorio al precio base.*/

        /**Debemos usar este recurso de redondeo al precio no optimizar el "sout" y llegar a mostrar por pantalla
         * números con 10 dígitos debido a los decimales.
         */
        double precioComfort = Math.round((precioBaseAleatorio + extraComfort) * 100.0) / 100.0;
        double precioEco = Math.round((precioBaseAleatorio + extraEco) * 100.0) / 100.0;
        double precioXL = Math.round((precioBaseAleatorio + extraXL) * 100.0) / 100.0;
        double precioPremium = Math.round((precioBaseAleatorio + extraPremium) * 100.0) / 100.0;
        double precioInclusivo = Math.round((precioBaseAleatorio + extraInclusivo) * 100.0) / 100.0;

        System.out.println("1. Comfort " + precioComfort + "$");
        System.out.println("2. Eco " + precioEco + "$");
        System.out.println("3. XL (Amb capacitat màxima per a 8 persones) " + precioXL + "$");
        System.out.println("4. Premium " + precioPremium + "$");
        System.out.println("5. Inclusiu (Habilitat per a persones amb mobilitat reduïda) " + precioInclusivo + "$");

        while (opcion < 1 || opcion > 5) { /**Validación para asegurar que el usuario elige una opción válida*/
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opció no vàlida. Torna-ho a intentar...");
            }
        }

        scanner.nextLine();

        indiceElegido = opcion - 1;

        switch (indiceElegido) { /**Esto muestra el precio de cada opición cuando el usuario ya ha elegido vehículo.*/
            case 0: /**Comfort*/
                extraSeleccionado = extraComfort;
                break;
            case 1: /**Eco*/
                extraSeleccionado = extraEco;
                break;
            case 2: /**XL*/
                extraSeleccionado = extraXL;
                break;
            case 3: /**Premium*/
                extraSeleccionado = extraPremium;
                break;
            case 4: /**Inclusivo*/
                extraSeleccionado = extraInclusivo;
                break;
        }

        if (extraNoche) {
            total += plusNocturnidad;
        }

        total += precioBaseAleatorio;
        total += extraSeleccionado;

        total = Math.round(total * 100.0) / 100.0;

        if (extraNoche) { /**Si hay extraNoche se muestra con un mensaje extra.*/
            indiceElegido = opcion - 1;
            System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBaseAleatorio +
                    "$\nPreu opció.......... " + extraSeleccionado + "$\nPreu Nocturnitat.......... " + plusNocturnidad +
                    "$\nTotal.......... " + total + "$");
        } else {
            indiceElegido = opcion - 1;
            System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBaseAleatorio +
                    "$\nPreu opció.......... " + extraSeleccionado + "$\nTotal.......... " + total + "$");

        }

        /**El usuario confirma que sigue queriendo dicha opción.*/
        System.out.println("Estàs segur/a de la teva elecció? (si/no): ");
        while (!confirmado) {
            confirmacion = scanner.nextLine();
            if (confirmacion.equalsIgnoreCase("si")) { /**Esta propiedad permite que la lectura de la palabra siempre sea correcta.*/
                confirmado = true;
            } else if (confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Has cancel·lat l'elecció. Torna a escollir...");
                break;
            } else {
                System.out.println("Si us plau, escriu 'si' per confirmar o 'no' per cancel·lar...");
            }
        }
    }
}