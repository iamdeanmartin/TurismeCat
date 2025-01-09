public static void vehicleRecomendation() {  /**Metodo en ingles*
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
        double total;
        double extraSeleccionado;

        /**Variables String*/
        String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
        String confirmacion;

        /**Variable boleana*/
        boolean confirmado = false;
        boolean extraNoche = ActualTime();

        Random random = new Random();

        System.out.println();

        System.out.println("Choose the vehicle you want to travel with (1-5):");

        while (!confirmado) {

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
            System.out.println("3. XL (With maximum capacity for 8 people) " + (precioXL) + "$");
            System.out.println("4. Premium " + (precioPremium) + "$");
            System.out.println("5. Inclusive (Accessible for people with reduced mobility) " + (precioInclusivo) + "$");

            while (opcion < 1 || opcion > 5) {
                opcion = scanner.nextInt();
                if (opcion < 1 || opcion > 5) {
                    System.out.println("Invalid option. Please try again...");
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

            if (extraNoche) {
                total += plusNocturnidad;
            }

            total += precioBaseAleatorio;
            total += extraSeleccionado;

            total = Math.round(total * 100.0) / 100.0;

            if (extraNoche) {
                indiceElegido = opcion - 1;

                System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                        + "\nBase price.......... " + precioBaseAleatorio + "$\nOption price.......... "
                        + extraSeleccionado + "$\nNight surcharge.......... " + plusNocturnidad + "$\nTotal.......... " + total + "$");
            } else {
                indiceElegido = opcion - 1;

                System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                        + "\nBase price.......... " + precioBaseAleatorio + "$\nOption price.......... "
                        + extraSeleccionado + "$\nTotal.......... " + total + "$");

            }

            System.out.println("Are you sure about your choice? (yes/no): ");

            while (!confirmado) {
                confirmacion = scanner.nextLine();
                if (confirmacion.equalsIgnoreCase("yes")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("You have canceled your choice. Please choose again...");
                    break;
                } else {
                    System.out.println("Please, type 'yes' to confirm or 'no' to cancel...");
                }
            }
        }
    }