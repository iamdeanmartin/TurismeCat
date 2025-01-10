import java.util.Random;
import java.util.Scanner;

public void main() {
}
//METODO 2.2
public static void PuntoRecomendacionDestino (String nombre) { //Metodo en español

    Scanner scanner = new Scanner(System.in);

    //Variable Numérica
    int opcion = 0;

    //Variable String
    String[] localizacionesBarcelona = {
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
    String[] ocio = {
            "Museu Picasso","Palau de la Música Catalana","Museu Joan Miró","Museu d'Art Contemporani de Barcelona",
            "Museu del Xocolata","Museu del Futbol Club Barcelona","Estadi Camp Nou","Poble Espanyol","La Rambla",
            "Mercat de la Boqueria","El Mercat de Sant Antoni","Plaça de Toros Monumental"
    };
    String[] lugaresHistoricos = {
            "La Sagrada Família","Museu Picasso","Palau de la Música Catalana","Museu Nacional d'Art de Catalunya",
            "Església de Santa Maria del Mar","El Barri Gòtic","Plaça de Catalunya","Plaça Espanya",
            "Catedral de Barcelona","Museu Joan Miró","Palau Güell","Casa Vicens","Plaça Reial",
            "Plaça de Sant Jaume","Arc de Triomf"
    };
    String[] zonasNaturales = {
            "Parc Güell","Parc de la Ciutadella","Montjuïc","Parc del Laberint d'Horta","Parc de Collserola","Tibidabo",
            "Platja de la Barceloneta","Parc de Cervantes"
    };
    String localizacionPuntoOrigen = "";

    //Variable Boleana
    boolean confirmado = false;
    boolean encontrado = false;
    boolean opcionValida = false;

    System.out.println("A continuación se te mostrarán unos filtros a elegir.\nEscoge uno y determina en qué localización te encuentras ahora mismo (1-3):\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio");

    opcion = scanner.nextInt();

    while (!confirmado) { //Bucle para punto origen

        scanner.nextLine();

        switch (opcion) {
            case 1:

                System.out.println("Escoge entre estas opciones:");
                for (int i = 0; i < lugaresHistoricos.length; i++) {
                    System.out.println((i + 1) + ". " + lugaresHistoricos[i]); //Se muestran todas las opciones del array (así en las 3 opciones).
                }

                while(!confirmado) {

                    localizacionPuntoOrigen = scanner.nextLine();

                    confirmado = false;

                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true; //Hace que salga de bucle de confirmación de localización.
                            System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                    }
                }
                break;
            case 2:

                System.out.println("Escoge entre estas opciones:");
                for (int i = 0; i < zonasNaturales.length; i++) {
                    System.out.println((i + 1) + ". " + zonasNaturales[i]);
                }

                while(!confirmado) {

                    localizacionPuntoOrigen = scanner.nextLine();

                    confirmado = false;


                    for (int i = 0; i < zonasNaturales.length; i++) {
                        if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true;
                            System.out.println("Lugar válido, has elegido: "  + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                    }
                }
                break;
            case 3:

                System.out.println("Escoge entre estas opciones:");
                for (int i = 0; i < ocio.length; i++) {
                    System.out.println((i + 1) + ". " + ocio[i]);
                }

                while (!confirmado) {
                    localizacionPuntoOrigen = scanner.nextLine();

                    confirmado = false;

                    for (int i = 0; i < ocio.length; i++) {
                        if (ocio[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                            confirmado = true;
                            System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                            break;
                        }
                    }
                    if (!confirmado) {
                        System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                    }
                }
                break;

            default:
                System.out.println("Opción no válida. Por favor, escoge una opción entre 1 y 4.");
        }
    }

    while (!opcionValida) { //Permitimos que el usuario elija un filtro.
        System.out.println();
        System.out.println("Escoge entre estas opciones a donde prefieres ir:");
        System.out.println("1. Lugares históricos");
        System.out.println("2. Zonas naturales");
        System.out.println("3. Ocio");
        System.out.println("4. Salir");

        opcion = scanner.nextInt();

        scanner.nextLine(); //Limpiamos el buffer

        switch (opcion) { //Recomendamos el lugar destino para el usuario.
            case 1:
                String lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];

                while (lugarHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) {
                    lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                }

                boolean seguirHistorico = true;

                while (seguirHistorico) {
                    System.out.println("¿Te gustaría ir a " + lugarHistorico + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + lugarHistorico + ".");
                        seguirHistorico = false;
                        opcionValida = true;
                    }
                    else if (respuesta.equalsIgnoreCase("no")) {
                        lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                        while (lugarHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) { //Nos asguramos una segunda vez ya que sino se recomienda igual
                            lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                        }
                    }
                    else {
                        System.out.println("Por favor, responde con 'sí' o 'no'.");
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
                    System.out.println("¿Te gustaría ir a " + zonaNatural + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + zonaNatural + ".");
                        seguirNatural = false;
                        opcionValida = true;
                    }
                    else if (respuesta.equalsIgnoreCase("no")) {
                        zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                        while (zonaNatural.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                        }
                    }
                    else {
                        System.out.println("Por favor, responde con 'sí' o 'no'.");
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
                    System.out.println("¿Te gustaría ir a " + lugarOcio + "? (sí/no)");
                    String respuesta = scanner.nextLine();
                    if (respuesta.equalsIgnoreCase("sí") || respuesta.equalsIgnoreCase("si")) {
                        System.out.println("Has elegido " + lugarOcio + ".");
                        seguirOcio = false;
                        opcionValida = true;
                    }
                    else if (respuesta.equalsIgnoreCase("no")) {
                        lugarOcio = ocio[new Random().nextInt(ocio.length)];
                        while (lugarOcio.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            lugarOcio = ocio[new Random().nextInt(ocio.length)];
                        }
                    }
                    else {
                        System.out.println("Por favor, responde con 'sí' o 'no'.");
                    }
                }
                break;

            case 4:

                MensajeDespedida(nombre);
                opcionValida = true;
                break;

            default:

                System.out.println("Opción no válida. Por favor, elige una opción válida...");
                break;
        }
    }
}

//Metodo Provisional para evitar errores

public static void MensajeDespedida(String nombre) {
}