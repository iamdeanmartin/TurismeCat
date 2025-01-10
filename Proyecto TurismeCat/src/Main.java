import java.util.Random;
import java.util.Scanner;

public void main() {
}

//Metodo de Recomendación de Punto
//Metodo en español

public static void PuntoRecomendacionDestino(String nombre) {
    Scanner scanner = new Scanner(System.in);
    int opcion = 0;
    String[] localizacionesBarcelona = {
            "La Sagrada Família","Parc Güell","Casa Batlló","La Pedrera", "Passeig de Gràcia",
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
    String localizacionPuntoOrigen = "";
    String localizacionPuntoDestino = "";
    System.out.println("Señor/a " + nombre + " introduzca donde se encuentra ahora mismo...");

    boolean confirmado = false;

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
            System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
            confirmado = true;
        } else {
            System.out.println("Lugar no encontrado por el sistema, intentelo de nuevo...");
        }
    }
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
    System.out.println();
    boolean opcionValida = false;
    while (!opcionValida) {
        System.out.println();
        System.out.println("Escoja entre estas opciones a donde prefiere ir:");
        System.out.println("1. Lugares históricos");
        System.out.println("2. Zonas naturales");
        System.out.println("3. Ocio");
        System.out.println("4. Salir");

        opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1:
                String lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                boolean seguirHistorico = true;
                while (seguirHistorico) {
                    System.out.println("¿Te gustaría ir a " + lugarHistorico + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + lugarHistorico + ".");
                        seguirHistorico = false;
                        opcionValida = true;
                    } else if (respuesta.equalsIgnoreCase("no")) {
                        lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                    } else {
                        System.out.println("Por favor, responda con 'sí' o 'no'.");
                    }
                }
                break;

            case 2:
                String zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                boolean seguirNatural = true;
                while (seguirNatural) {
                    System.out.println("¿Te gustaría ir a " + zonaNatural + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + zonaNatural + ".");
                        seguirNatural = false;
                        opcionValida = true;
                    } else if (respuesta.equalsIgnoreCase("no")) {
                        zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                    } else {
                        System.out.println("Por favor, responda con 'sí' o 'no'.");
                    }
                }
                break;

            case 3:
                String lugarOcio = ocio[new Random().nextInt(ocio.length)];
                boolean seguirOcio = true;
                while (seguirOcio) {
                    System.out.println("¿Te gustaría ir a " + lugarOcio + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + lugarOcio + ".");
                        seguirOcio = false;
                        opcionValida = true;
                    } else if (respuesta.equalsIgnoreCase("no")) {
                        lugarOcio = ocio[new Random().nextInt(ocio.length)];
                    } else {
                        System.out.println("Por favor, responda con 'sí' o 'no'.");
                    }
                }
                break;

            case 4:
                System.out.println("Muchísimas gracias por haber trabajado con nosotros " + nombre + ". Esperamos volver a proporcionarle nuestros servicios muy pronto...");
                opcionValida = true;
                break;

            default:
                System.out.println("Opción no válida. Por favor, elija una opción válida.");
                break;
        }
}
}