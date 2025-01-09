public static void PuntOrigenDesti (String nom) { //Metodo en catalan

    //Variable String
    String localizacionPuntoOrigen = "";
    String localizacionPuntoDestino = "";

    //Variable Boleana
    boolean confirmado = false;
    boolean confirmado2 = false;

    Scanner scanner = new Scanner(System.in);

    String[] localizacionesBarcelona = {
            "La Sagrada Família", "Parc Güell", "Casa Batlló", "La Pedrera",
            "Museu Picasso", "Palau de la Música Catalana", "Parc de la Ciutadella", "Montjuïc",
            "Plaça de Catalunya", "La Rambla", "Castell de Montjuïc", "Museu Nacional d'Art de Catalunya",
            "Església de Santa Maria del Mar", "El Barri Gòtic", "Parc del Laberint d'Horta", "Plaça Espanya", "Museu d'Història de Barcelona",
            "Avinguda Diagonal", "Platja de la Barceloneta", "El Born", "Mercat de la Boqueria", "Hospital de Sant Pau",
            "Carrer del Bisbe", "Plaça del Sol", "Parc de Montjuïc", "Poble Espanyol", "Passeig de Gràcia",
            "Tibidabo", "Catedral de Barcelona", "El Mercat de Sant Antoni", "Museu Joan Miró",
            "Palau Güell", "Plaça Major", "Casa Vicens", "La Barceloneta", "Parc de Cervantes",
            "Museu d'Art Contemporani de Barcelona", "Biblioteca de Catalunya", "Casa de les Punxes",
            "Plaça Reial", "Plaça de Sant Jaume", "Museu del Xocolata", "La Boqueria",
            "La Rambla del Raval", "Arc de Triomf", "Parc de Collserola", "Estadi Camp Nou", "Casa Amatller",
            "Palau de les Arts Reina Sofía", "Plaça de Toros Monumental", "Museu del Futbol Club Barcelona"
    };

    System.out.println("Señor/a " + nom + " introdueixi on está ara mateix...");

    while (!confirmado) {
        localizacionPuntoOrigen = scanner.nextLine();
        boolean encontrado = false;
        for (int i = 0; i < localizacionesBarcelona.length; i++) {
            if (localizacionesBarcelona[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoOrigen);
            confirmado = true;
        } else {
            System.out.println("Lloc no trobat pel sistema, intenti-ho de nou...");
        }
    }

    System.out.println();

    System.out.println("Ara introdueixi on vol anar...");

    while (!confirmado2) {
        localizacionPuntoDestino = scanner.nextLine();
        boolean encontrado = false;
        for (int i = 0; i < localizacionesBarcelona.length; i++) {
            if (localizacionesBarcelona[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoDestino);
            confirmado2 = true;
        } else {
            System.out.println("Lloc no trobat pel sistema, intenti-ho de nou...");
        }
    }
}