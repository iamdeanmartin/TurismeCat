//Metodo en ingles
public static void OriginPointDestination(String name) {
    Scanner scanner = new Scanner(System.in);

    // List of locations in Barcelona
    String[] localizacionesBarcelona = {
            "La Sagrada Família", "Parc Güell", "Casa Batlló", "La Pedrera",
            "Museu Picasso", "Palau de la Música Catalana", "Parc de la Ciutadella", "Montjuïc",
            "Plaça de Catalunya", "La Rambla", "Montjuïc", "Museu Nacional d'Art de Catalunya",
            "Església de Santa Maria del Mar", "El Barri Gòtic", "Parc del Laberint d'Horta", "Plaça Espanya", "Museu d'Història de Barcelona",
            "Avinguda Diagonal", "Platja de la Barceloneta", "El Born", "Mercat de la Boqueria", "Hospital de Sant Pau",
            "Carrer del Bisbe", "Plaça del Sol", "Parc de Montjuïc", "Poble Espanyol",
            "Tibidabo", "Catedral de Barcelona", "El Mercat de Sant Antoni", "Museu Joan Miró",
            "Palau Güell", "Plaça Major", "Casa Vicens", "La Barceloneta", "Parc de Cervantes",
            "Museu d'Art Contemporani de Barcelona", "Biblioteca de Catalunya", "Casa de les Punxes",
            "Plaça Reial", "Plaça de Sant Jaume", "Museu del Xocolata", "La Boqueria", "Passeig de Gràcia",
            "La Rambla del Raval", "Arc de Triomf", "Parc de Collserola", "Estadi Camp Nou", "Casa Amatller",
            "Palau de les Arts Reina Sofía", "Plaça de Toros Monumental", "Museu del Futbol Club Barcelona"
    };

    String localizacionPuntoOrigen = "";
    String localizacionPuntoDestino = "";
    System.out.println("Dear " + name + ", please enter the place you are at the moment...");

    boolean confirmed = false;

    while (!confirmed) {
        localizacionPuntoOrigen = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < localizacionesBarcelona.length; i++) {
            if (localizacionesBarcelona[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Valid place, you have chosen: " + localizacionPuntoOrigen);
            confirmed = true;
        } else {
            System.out.println("Place not found in the system, please try again...");
        }
    }
    System.out.println();
    System.out.println("Now, please enter where you want to go...");
    boolean confirmed2 = false;
    while (!confirmed2) {
        localizacionPuntoDestino = scanner.nextLine();
        boolean found = false;
        for (int i = 0; i < localizacionesBarcelona.length; i++) {
            if (localizacionesBarcelona[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Valid place, you have chosen: " + localizacionPuntoDestino);
            confirmed2 = true;
        } else {
            System.out.println("Place not found in the system, please try again...");
        }
    }
}