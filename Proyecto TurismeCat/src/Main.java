import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }

    //METODO. 2
    public static void PuntoOrigenDestino(String nombre) { // Metodo en español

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

                    while (!confirmado) {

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

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        confirmado = false;


                        for (int i = 0; i < zonasNaturales.length; i++) {
                            if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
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

            System.out.println("Ahora determina a dónde quieres ir. Escoge entre estas opciones:\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio\n4.Salir");

            opcion = scanner.nextInt();

            while (!confirmado2) { //Bucle para punto destino

                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println((i + 1) + ". " + lugaresHistoricos[i]);
                        }

                        while (!confirmado2) {

                            localizacionPuntoDestino = scanner.nextLine();

                            if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                            } else {
                                confirmado2 = false;

                                for (int i = 0; i < lugaresHistoricos.length; i++) {
                                    if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                                }
                            }
                        }
                        break;
                    case 2:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < zonasNaturales.length; i++) {
                            System.out.println((i + 1) + ". " + zonasNaturales[i]);
                        }

                        while (!confirmado2) {

                            localizacionPuntoDestino = scanner.nextLine();

                            if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                            } else {
                                confirmado2 = false;


                                for (int i = 0; i < zonasNaturales.length; i++) {
                                    if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                                }
                            }
                        }

                        break;

                    case 3:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < ocio.length; i++) {
                            System.out.println((i + 1) + ". " + ocio[i]);
                        }

                        while (!confirmado2) {

                            localizacionPuntoDestino = scanner.nextLine();

                            if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                System.out.println("No puedes elegir el mismo lugar como destino que el de origen. Intenta de nuevo.");
                            } else {
                                confirmado2 = false;

                                for (int i = 0; i < ocio.length; i++) {
                                    if (ocio[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
                                }
                            }
                        }

                        break;

                    default:
                        System.out.println("Opción no válida. Por favor, escoge una opción entre 1 y 4.");
                }
            }
        }
    }
}