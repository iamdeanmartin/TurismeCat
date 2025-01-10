public void main() {
}

public static void PuntRecomendacioDesti(String nom) {  /**Metodo en catalan*/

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
                "Parc Güell", "Parc de la Ciutadella", "Montjuïc", "Parc del Laberint d'Horta", "Parc de Collserola", "Tibidabo",
                "Platja de la Barceloneta", "Parc de Cervantes"
        };
        String localizacionPuntoOrigen = "";


        /**Variable Boleana*/
        boolean confirmado = false;
        boolean opcionValida = false;

        System.out.println("A continuació se't mostraran uns filtres a triar.\nEscull un i determina en quina localització et trobes ara mateix (1-3):\n1.Llocs històrics\n2.Zones naturals\n3.Oci\n4.Sortir");

        opcion = scanner.nextInt();

        while (!confirmado) {

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        System.out.println((i + 1) + ". " + lugaresHistoricos[i]);
                    }

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou e introdueix el nom de la localització...");
                        }
                    }
                    break;
                case 2:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < zonasNaturales.length; i++) {
                        System.out.println((i + 1) + ". " + zonasNaturales[i]);
                    }

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < zonasNaturales.length; i++) {
                            if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou e introdueix el nom de la localització...");
                        }
                    }
                    break;
                case 3:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < ocio.length; i++) {
                        System.out.println((i + 1) + ". " + ocio[i]);
                    }

                    while (!confirmado) {
                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < ocio.length; i++) {
                            if (ocio[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou e introdueix el nom de la localització...");
                        }
                    }
                    break;

                default:
                    System.out.println("Opció no vàlida. Si us plau, escull una opció entre 1 i 4.");
            }
        }

        while (!opcionValida) {
            System.out.println();
            System.out.println("Escull entre aquestes opcions a on prefereixes anar:");
            System.out.println("1. Llocs històrics");
            System.out.println("2. Zones naturals");
            System.out.println("3. Oci");
            System.out.println("4. Sortir");

            opcion = scanner.nextInt();

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    String lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];

                    /** Asegurarse de que el lugar recomendado no sea el mismo que el de origen */
    while (lugarHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) {
        lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
    }

    boolean seguirHistorico = true;

    while (seguirHistorico) {
        System.out.println("T'agradaria anar a " + lugarHistorico + "? (sí/no)");
        String respuesta = scanner.nextLine();
        if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
            System.out.println("Has triat " + lugarHistorico + ".");
            seguirHistorico = false;
            opcionValida = true;
        } else if (respuesta.equalsIgnoreCase("no")) {
            lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
            while (lugarHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) { //Nos asguramos una segunda vez ya que sino se recomienda igual
                lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
            }
        } else {
            System.out.println("Si us plau, respon amb 'sí' o 'no'.");
        }
    }
    break;

    case 2:

    String zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];

    while (zonaNatural.equalsIgnoreCase(localizacionPuntoOrigen)) {
        zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
    }

    boolean seguirNatural = true;

    while (seguirNatural) {
        System.out.println("T'agradaria anar a " + zonaNatural + "? (sí/no)");
        String respuesta = scanner.nextLine();
        if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
            System.out.println("Has triat " + zonaNatural + ".");
            seguirNatural = false;
            opcionValida = true;
        } else if (respuesta.equalsIgnoreCase("no")) {
            zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
            while (zonaNatural.equalsIgnoreCase(localizacionPuntoOrigen)) {
                zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
            }
        } else {
            System.out.println("Si us plau, respon amb 'sí' o 'no'.");
        }
    }
    break;

    case 3:

    String lugarOcio = ocio[new Random().nextInt(ocio.length)];

    while (lugarOcio.equalsIgnoreCase(localizacionPuntoOrigen)) {
        lugarOcio = ocio[new Random().nextInt(ocio.length)];
    }

    boolean seguirOcio = true;

    while (seguirOcio) {
        System.out.println("T'agradaria anar a " + lugarOcio + "? (sí/no)");
        String respuesta = scanner.nextLine();
        if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
            System.out.println("Has triat " + lugarOcio + ".");
            seguirOcio = false;
            opcionValida = true;
        } else if (respuesta.equalsIgnoreCase("no")) {
            lugarOcio = ocio[new Random().nextInt(ocio.length)];
            while (lugarOcio.equalsIgnoreCase(localizacionPuntoOrigen)) {
                lugarOcio = ocio[new Random().nextInt(ocio.length)];
            }
        } else {
            System.out.println("Si us plau, respon amb 'sí' o 'no'.");
        }
    }
    break;

    case 4:

    MissatgeAcomiadament(nom);
    opcionValida = true;
    break;

    default:

    System.out.println("Opció no vàlida. Si us plau, escull una opció vàlida...");
    break;
}
    }
}

/**Mètode provisional para evitar errores*/
public static void MissatgeAcomiadament(String nom) {
}