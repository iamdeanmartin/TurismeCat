public static void OriginPointDestination(String name) {  //Metodo en ingles

    // Variables de localización
    String localizacionPuntoOrigen = "";
    String localizacionPuntoDestino = "";

    // Variables booleanas
    boolean confirmado = false;
    boolean confirmado2 = false;

    // Variable numérica
    int opcion = 0;

    Scanner scanner = new Scanner(System.in);

    //Variable String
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
            "Parc Güell", "Parc de la Ciutadella", "Montjuïc", "Parc del Laberint d'Horta", "Parc de Collserola", "Tibidabo",
            "Platja de la Barceloneta", "Parc de Cervantes"
    };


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

                while(!confirmado) {

                    localizacionPuntoOrigen = scanner.nextLine();

                    confirmado = false;

                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true;
                            System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Location not found by the system, please try again...");
                    }
                }
                break;
            case 2:

                System.out.println("Choose from the following options:");
                for (int i = 0; i < zonasNaturales.length; i++) {
                    System.out.println((i + 1) + ". " + zonasNaturales[i]);
                }

                while(!confirmado) {

                    localizacionPuntoOrigen = scanner.nextLine();

                    confirmado = false;


                    for (int i = 0; i < zonasNaturales.length; i++) {
                        if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true;
                            System.out.println("Valid location, you have chosen: "  + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Location not found by the system, please try again...");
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

                    confirmado = false;

                    for (int i = 0; i < ocio.length; i++) {
                        if (ocio[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true;
                            System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Location not found by the system, please try again...");
                    }
                }
                break;

            default:
                System.out.println("Invalid option. Please choose an option between 1 and 4.");
        }
    }

    System.out.println("Now determine where you want to go. Choose from the following options:\n1.Historical places\n2.Natural areas\n3.Leisure\n4.Exit");

    opcion = scanner.nextInt();

    while (!confirmado2) {

        scanner.nextLine();

        switch (opcion) {
            case 1:
                System.out.println("Choose from the following options:");
                for (int i = 0; i < lugaresHistoricos.length; i++) {
                    System.out.println((i + 1) + ". " + lugaresHistoricos[i]);
                }

                while(!confirmado2) {

                    localizacionPuntoDestino = scanner.nextLine();

                    if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                    }
                    else {
                        confirmado2 = false;

                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                confirmado2 = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoDestino);
                                break;
                            }
                        }
                        if (!confirmado2) {
                            System.out.println("Location not found by the system, please try again...");
                        }
                    }
                }

                break;

            case 2:

                System.out.println("Choose from the following options:");
                for (int i = 0; i < zonasNaturales.length; i++) {
                    System.out.println((i + 1) + ". " + zonasNaturales[i]);
                }

                while(!confirmado2) {

                    localizacionPuntoOrigen = scanner.nextLine();

                    if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                    } else {

                        confirmado2 = false;


                        for (int i = 0; i < zonasNaturales.length; i++) {
                            if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado2 = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado2) {
                            System.out.println("Location not found by the system, please try again...");
                        }
                    }
                }

                break;

            case 3:

                System.out.println("Choose from the following options:");
                for (int i = 0; i < ocio.length; i++) {
                    System.out.println((i + 1) + ". " + ocio[i]);
                }

                while (!confirmado2) {
                    localizacionPuntoDestino = scanner.nextLine();

                    if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                        System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                    }
                    else {
                        confirmado2 = false;

                        for (int i = 0; i < ocio.length; i++) {
                            if (ocio[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                confirmado2 = true;
                                System.out.println("Valid location, you have chosen: " + localizacionPuntoDestino);
                                break;
                            }
                        }
                        if (!confirmado2) {
                            System.out.println("Location not found by the system, please try again...");
                        }
                    }
                }
                break;

            default:
                System.out.println("Invalid option. Please choose an option between 1 and 4.");
        }
    }
}