public void main() {
}

public static void RecomendationDestinationPoint(String name) { /**Metodo en ingles*/

        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int opcion;

        /**Variable String*/
        String[] ocio = {
                "Museu Picasso", "Palau de la Música Catalana", "Museu Joan Miró", "Museu d'Art Contemporani de Barcelona",
                "Museu del Xocolata", "Museu del Futbol Club Barcelona", "Estadi Camp Nou", "Poble Espanyol", "La Rambla",
                "Mercat de la Boqueria", "El Mercat de Sant Antoni", "Plaça de Toros Monumental"
        };
        String[] lugaresHistoricos = {
                "La Sagrada Família", "Museu Picasso", "Palau de la Música Catalana", "Museu Nacional d'Art de Catalunya",
                "Església de Santa Maria del Mar", "El Barri Gòtic", "Plaça de Catalunya", "Plaça Espanya",
                "Catedral de Barcelona", "Museu Joan Miró", "Palau Güell", "Casa Vicens", "Plaça Reial",
                "Plaça de Sant Jaume", "Arc de Triomf"
        };
        String[] zonasNaturales = {
                "Parc Güell", "Parc de la Ciutadella", "Montjuïc", "Parc del Laberint d'Horta", "Parc de Collserola", "Tibidabo ",
                "Platja de la Barceloneta", "Parc de Cervantes"
        };
        String localizacionPuntoOrigen = "";

        /**Variable Boleana*/
        boolean confirmado = false;
        boolean opcionValida = false;


        System.out.println("The following filters will be shown. Choose one and determine where you are currently (1-3):\n1.Historical places\n2.Natural areas\n3.Leisure\n4.Exit");

        opcion = scanner.nextInt();

        while (!confirmado) {

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Choose from the following options:");
                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        System.out.println((i + 1) + ". " + lugaresHistoricos[i]);
                    }

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Location not found by the system, please try again by introducing the name of the location...");
                        }
                    }
                    break;
                case 2:

                    System.out.println("Choose from the following options:");
                    for (int i = 0; i < zonasNaturales.length; i++) {
                        System.out.println((i + 1) + ". " + zonasNaturales[i]);
                    }

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < zonasNaturales.length; i++) {
                            if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Location not found by the system, please try again by introducing the name of the location...");
                        }
                    }
                    break;
                case 3:

                    System.out.println("Choose from the following options:");
                    for (int i = 0; i < ocio.length; i++) {
                        System.out.println((i + 1) + ". " + ocio[i]);
                    }

                    while (!confirmado) {
                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < ocio.length; i++) {
                            if (ocio[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Location not found by the system, please try again by introducing the name of the location... ");
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please choose an option between 1 and 4.");
            }
        }

        while (!opcionValida) {
            System.out.println();
            System.out.println("Choose one of the following options for your destination:");
            System.out.println("1. Historical places");
            System.out.println("2. Natural areas");
            System.out.println("3. Leisure");
            System.out.println("4. Exit");

            opcion = scanner.nextInt();

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    String lugaresHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];

                    while (lugaresHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        lugaresHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                    }

                    boolean continueHistorical = true;

                    while (continueHistorical) {
                        System.out.println("Would you like to go to " + lugaresHistorico + "? (yes/no)");
                        String response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println("You have chosen " + lugaresHistorico + ".");
                            continueHistorical = false;
                            opcionValida = true;
                        } else if (response.equalsIgnoreCase("no")) {
                            lugaresHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                            while (lugaresHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) { //Nos asguramos una segunda vez ya que sino se recomienda igual
                                lugaresHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                            }
                        } else {
                            System.out.println("Please respond with 'yes' or 'no'.");
                        }
                    }
                    break;

                case 2:

                    String zonasNaturale = zonasNaturales[new Random().nextInt(zonasNaturales.length)];

                    while (zonasNaturale.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        zonasNaturale = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                    }

                    boolean continueNatural = true;

                    while (continueNatural) {
                        System.out.println("Would you like to go to " + zonasNaturale + "? (yes/no)");
                        String response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println("You have chosen " + zonasNaturale + ".");
                            continueNatural = false;
                            opcionValida = true;
                        } else if (response.equalsIgnoreCase("no")) {
                            zonasNaturale = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                            while (zonasNaturale.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                zonasNaturale = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                            }
                        } else {
                            System.out.println("Please respond with 'yes' or 'no'.");
                        }
                    }
                    break;

                case 3:

                    String ocio2 = ocio[new Random().nextInt(ocio.length)];

                    while (ocio2.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        ocio2 = ocio[new Random().nextInt(ocio.length)];
                    }

                    boolean continueLeisure = true;

                    while (continueLeisure) {
                        System.out.println("Would you like to go to " + ocio2 + "? (yes/no)");
                        String response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            System.out.println("You have chosen " + ocio2 + ".");
                            continueLeisure = false;
                            opcionValida = true;
                        } else if (response.equalsIgnoreCase("no")) {
                            ocio2 = ocio[new Random().nextInt(ocio.length)];
                            while (ocio2.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                ocio2 = ocio[new Random().nextInt(ocio.length)];
                            }
                        } else {
                            System.out.println("Please respond with 'yes' or 'no'.");
                        }
                    }
                    break;

                case 4:

                    MessageFarewell(name);
                    opcionValida = true;
                    break;

                default:
                    System.out.println("Invalid option. Please choose a valid option...");
                    break;
            }
    }
}

/**Metodo provisional para evitar errores*/
public static void MessageFarewell(String name) {
}