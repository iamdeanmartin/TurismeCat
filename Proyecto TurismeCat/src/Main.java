public void main() {
}

public static void RecomendationDestinationPoint(String name) { //Metodo en ingles

    Scanner scanner = new Scanner(System.in);

    //Variable Numérica
    int option = 0;

    //Variable String
    String[] barcelonaLocations = {
            "La Sagrada Família","Parc Güell","Casa Batlló","La Pedrera","Passeig de Gràcia",
            "Museu Picasso","Palau de la Música Catalana","Parc de la Ciutadella","Montjuïc",
            "Plaça de Catalunya","La Rambla","Castell de Montjuïc","Museu Nacional d'Art de Catalunya",
            "Església de Santa Maria del Mar","El Barri Gòtic","Parc del Laberint d'Horta","Plaça Espanya","Museu d'Història de Barcelona",
            "Avinguda Diagonal","Platja de la Barceloneta","El Born","Mercat de la Boqueria","Hospital de Sant Pau",
            "Carrer del Bisbe","Plaça del Sol","Parc de Montjuïc","Poble Espanyol",
            "Tibidabo","Catedral de Barcelona","El Mercat de Sant Antoni","Museu Joan Miró",
            "Palau Güell","Plaça Major","Casa Vicens","La Barceloneta","Parc de Cervantes",
            "Museu d'Art Contemporani de Barcelona","Biblioteca de Catalunya","Casa de les Punxes",
            "Plaça Reial","Plaça de Sant Jaume","Museu del Xocolata","La Boqueria",
            "La Rambla del Raval","Arc de Triomf","Parc de Collserola","Estadi Camp Nou","Casa Amatller",
            "Palau de les Arts Reina Sofía","Plaça de Toros Monumental","Museu del Futbol Club Barcelona"
    };
    String[] leisure = {
            "Museu Picasso","Palau de la Música Catalana","Museu Joan Miró","Museu d'Art Contemporani de Barcelona",
            "Museu del Xocolata","Museu del Futbol Club Barcelona","Estadi Camp Nou","Poble Espanyol","La Rambla",
            "Mercat de la Boqueria","El Mercat de Sant Antoni","Plaça de Toros Monumental"
    };
    String[] historicalSites = {
            "La Sagrada Família","Museu Picasso","Palau de la Música Catalana","Museu Nacional d'Art de Catalunya",
            "Església de Santa Maria del Mar", "El Barri Gòtic", "Plaça de Catalunya","Plaça Espanya",
            "Catedral de Barcelona","Museu Joan Miró","Palau Güell","Casa Vicens","Plaça Reial",
            "Plaça de Sant Jaume","Arc de Triomf"
    };
    String[] naturalZones = {
            "Parc Güell","Parc de la Ciutadella","Montjuïc","Parc del Laberint d'Horta","Parc de Collserola","Tibidabo",
            "Platja de la Barceloneta","Parc de Cervantes"
    };
    String currentLocation = "";
    String destinationLocation = "";

    //Variable Boleana
    boolean confirmed = false;
    boolean validOption = false;
    boolean found = false;

    System.out.println(name + ", please enter where you are currently located...");

    while (!confirmed) {
        currentLocation = scanner.nextLine();
        for (int i = 0; i < barcelonaLocations.length; i++) {
            if (barcelonaLocations[i].equalsIgnoreCase(currentLocation)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Valid place, you have chosen: " + currentLocation);
            confirmed = true;
        } else {
            System.out.println("Place not found by the system, please try again...");
        }
    }

    while (!validOption) {
        System.out.println();
        System.out.println("Choose one of the following options for your destination:");
        System.out.println("1. Historical places");
        System.out.println("2. Natural areas");
        System.out.println("3. Leisure");
        System.out.println("4. Exit");

        option = scanner.nextInt();

        scanner.nextLine();

        switch (option) {
            case 1:

                String historicalPlace = historicalSites[new Random().nextInt(historicalSites.length)];

                boolean continueHistorical = true;

                while (continueHistorical) {
                    System.out.println("Would you like to go to " + historicalPlace + "? (yes/no)");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println("You have chosen " + historicalPlace + ".");
                        continueHistorical = false;
                        validOption = true;
                    }
                    else if (response.equalsIgnoreCase("no")) {
                        historicalPlace = historicalSites[new Random().nextInt(historicalSites.length)];
                    }
                    else {
                        System.out.println("Please respond with 'yes' or 'no'.");
                    }
                }
                break;

            case 2:

                String naturalZone = naturalZones[new Random().nextInt(naturalZones.length)];

                boolean continueNatural = true;

                while (continueNatural) {
                    System.out.println("Would you like to go to " + naturalZone + "? (yes/no)");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println("You have chosen " + naturalZone + ".");
                        continueNatural = false;
                        validOption = true;
                    }
                    else if (response.equalsIgnoreCase("no")) {
                        naturalZone = naturalZones[new Random().nextInt(naturalZones.length)];
                    }
                    else {
                        System.out.println("Please respond with 'yes' or 'no'.");
                    }
                }
                break;

            case 3:

                String leisurePlace = leisure[new Random().nextInt(leisure.length)];

                boolean continueLeisure = true;

                while (continueLeisure) {
                    System.out.println("Would you like to go to " + leisurePlace + "? (yes/no)");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        System.out.println("You have chosen " + leisurePlace + ".");
                        continueLeisure = false;
                        validOption = true;
                    }
                    else if (response.equalsIgnoreCase("no")) {
                        leisurePlace = leisure[new Random().nextInt(leisure.length)];
                    }
                    else {
                        System.out.println("Please respond with 'yes' or 'no'.");
                    }
                }
                break;

            case 4:

                MessageFarewell(name);
                validOption = true;
                break;

            default:
                System.out.println("Invalid option. Please choose a valid option...");
                break;
        }
    }
}

//Metodo provisional para evitar errores
public static void MessageFarewell(String name) {
}