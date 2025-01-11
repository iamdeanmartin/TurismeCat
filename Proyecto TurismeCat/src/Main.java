
import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /**Variables String*/
        String nombre = "";

        /**Variables Numéricas*/
        int opcion;

        /**Variable Boleana*/
        boolean opcionValida = false;

        /**Inicio Programa*/
        System.out.println("Escoge el idioma que le corresponda / " +
                "Choose the language that corresponds to you (1-4):\n1.Catalán/Catalan...\n2.Español/Spanish...\n3.Inglés/English...\n4.Salir...");

        while (!opcionValida) {

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Benvingut a TurismeCat. Introdueix el teu nom...");
                    nombre = scanner.nextLine();

                    /**Llamada metodos*/
                    MenuPrincipalCatalan(nombre);
                    /**Cerrada Metodos*/

                    opcionValida = true;
                    break;
                case 2:

                    System.out.println("Bienvenido a TurismeCat. Introduce tu nombre por favor...");
                    nombre = scanner.nextLine();

                    /**LLamada métodos*/
                    MenuPrincipal(nombre);
                    /**Cerrada Métodos*/

                    opcionValida = true;
                    break;
                case 3:

                    System.out.println("Welcome to TurismeCat. Please enter your name...");
                    nombre = scanner.nextLine();

                    /**LLamada Metodos*/
                    InitialMenu(nombre);
                    /**Cerrada Metodos*/

                    opcionValida = true;
                    break;
                case 4:

                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;
                default:

                    System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
            }
        }
    }


    /**METODO. 1*/
    public static void MenuPrincipal(String nombre) { /**Metodo en Español*/

        Scanner scanner = new Scanner(System.in);
        /**Variable Numérica*/
        int opcion;

        /**Variable Boleana*/
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Elige la opción deseada entre las disponibles (1-4):\n1.Viaje Planeado..." +
                    "\n2.Necesito recomendación...\n3.Salir...");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    PuntoOrigenDestino();
                    System.out.println();
                    RecomendacionVehiculo();
                    System.out.println();
                    EleccionRiders();
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true; /**Cuando el valor es correcto actua como salida.*/
                    break;

                case 2:

                    PuntoRecomendacionDestino(nombre);
                    System.out.println();
                    RecomendacionVehiculo();
                    System.out.println();
                    EleccionRiders();
                    System.out.println();
                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;

                case 3:

                    MensajeDespedida(nombre);
                    opcionValida = true;
                    break;

                default:

                    System.out.println("¡¡ERROR!! Por favor, elige una opción válida...");
                    break;
            }
        }
    }

    /**Metodo Menu principal en catalan*/
    public static void MenuPrincipalCatalan(String nombre) { /**Metodo en Catalán*/

        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int opcion;

        /**Variable Boleana*/
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Tria l'opció desitjada entre les disponibles (1-4):\n1.Viatge planejat...\n" +
                    "2.Necessito recomanació... \n3.Sortir...  ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    PuntOrigenDesti();
                    System.out.println();
                    RecomenacioVehicle();
                    System.out.println();
                    EleccioRider();
                    System.out.println();
                    MissatgeAcomiadament(nombre);
                    opcionValida = true;
                    break;

                case 2:
                    PuntRecomendacioDesti(nombre);
                    System.out.println();
                    RecomenacioVehicle();
                    System.out.println();
                    EleccioRider();
                    System.out.println();
                    MissatgeAcomiadament(nombre);
                    opcionValida = true;
                    break;

                case 3:

                    MissatgeAcomiadament(nombre);
                    opcionValida = true;
                    break;

                default:

                    System.out.println("¡¡ERROR!! Si us plau, trieu una opció vàlida...");
                    break;
            }
        }
    }

    public static void InitialMenu(String nombre) { /**Metodo en inglés*/

        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int opcion;

        /**Variable Boleana*/
        boolean validOption = false;

        while (!validOption) {

            System.out.println("Choose the desired option from the available ones (1-4):\n1.Planned Trip...\n" +
                    "2.I need a recommendation... \n3.Exit...");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    OriginPointDestination();
                    System.out.println();
                    vehicleRecomendation();
                    System.out.println();
                    RiderChoice();
                    System.out.println();
                    MessageFarewell(nombre);
                    validOption = true;
                    break;

                case 2:

                    RecomendationDestinationPoint(nombre);
                    System.out.println();
                    vehicleRecomendation();
                    System.out.println();
                    RiderChoice();
                    System.out.println();
                    MessageFarewell(nombre);
                    validOption = true;
                    break;

                case 3:

                    MessageFarewell(nombre);
                    validOption = true;
                    break;

                default:

                    System.out.println("¡¡ERROR!! Please choose a valid option...");
                    break;
            }
        }
    }

    /**METODO. 2*/
    public static void PuntoOrigenDestino() { /**Metodo en español*/

        /**Variables de localización*/
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino;

        /**Variables booleanas*/
        boolean confirmado = false;
        boolean confirmado2 = false;

        /**Variable numérica*/
        int opcion;

        Scanner scanner = new Scanner(System.in);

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

        System.out.println("A continuación se te mostrarán unos filtros a elegir.\nEscoge uno y determina en qué localización te encuentras ahora mismo (1-3):\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio");

        opcion = scanner.nextInt();

        while (!confirmado) { /**Bucle para punto origen*/

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Escoge entre estas opciones:");
                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        System.out.println((i + 1) + ". " + lugaresHistoricos[i]); /**Se muestran todas las opciones del array (así en las 3 opciones).*/
                    }

                    while (!confirmado) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true; /**Hace que salga de bucle de confirmación de localización.*/
                                System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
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

                        for (int i = 0; i < zonasNaturales.length; i++) {
                            if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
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

                        for (int i = 0; i < ocio.length; i++) {
                            if (ocio[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                confirmado = true;
                                System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                                break;
                            }
                        }
                        if (!confirmado) {
                            System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
                        }
                    }
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, escoge una opción entre 1 y 4.");
            }

            System.out.println("Ahora determina a dónde quieres ir. Escoge entre estas opciones:\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio\n4.Salir");

            opcion = scanner.nextInt();

            while (!confirmado2) { /**Bucle para punto destino*/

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

                                for (int i = 0; i < lugaresHistoricos.length; i++) {
                                    if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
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

                                for (int i = 0; i < zonasNaturales.length; i++) {
                                    if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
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

                                for (int i = 0; i < ocio.length; i++) {
                                    if (ocio[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                        confirmado2 = true;
                                        System.out.println("Lugar válido, has elegido: " + localizacionPuntoDestino);
                                        break;
                                    }
                                }
                                if (!confirmado2) {
                                    System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introuduzca el nombre de la localización...");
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

    public static void PuntOrigenDesti() { /**Metodo en catalan*/

        /**Variables de localización*/
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino;

        /**Variables booleanas*/
        boolean confirmado = false;
        boolean confirmado2 = false;

        /**Variable numérica*/
        int opcion;

        Scanner scanner = new Scanner(System.in);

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
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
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
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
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
                            System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
                        }
                    }
                    break;

                default:
                    System.out.println("Opció no vàlida. Si us plau, escull una opció entre 1 i 4.");
            }
        }

        System.out.println("Ara determina on vols anar. Escull entre aquestes opcions:\n1.Llocs històrics\n2.Zones naturals\n3.Oci\n4.Sortir");

        opcion = scanner.nextInt();

        while (!confirmado2) {

            scanner.nextLine();

            switch (opcion) {
                case 1:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < lugaresHistoricos.length; i++) {
                        System.out.println((i + 1) + ". " + lugaresHistoricos[i]);
                    }

                    while (!confirmado2) {

                        localizacionPuntoDestino = scanner.nextLine();

                        if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            System.out.println("No pots triar el mateix lloc com a destinació que el d'origen. Torna a intentar.");
                        } else {

                            for (int i = 0; i < lugaresHistoricos.length; i++) {
                                if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                    confirmado2 = true;
                                    System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoDestino);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
                            }
                        }
                    }

                    break;

                case 2:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < zonasNaturales.length; i++) {
                        System.out.println((i + 1) + ". " + zonasNaturales[i]);
                    }

                    while (!confirmado2) {

                        localizacionPuntoDestino = scanner.nextLine();

                        if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            System.out.println("No pots triar el mateix lloc com a destinació que el d'origen. Torna a intentar.");
                        } else {

                            for (int i = 0; i < zonasNaturales.length; i++) {
                                if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                    confirmado2 = true;
                                    System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoDestino);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
                            }
                        }
                    }

                    break;

                case 3:

                    System.out.println("Escull entre aquestes opcions:");
                    for (int i = 0; i < ocio.length; i++) {
                        System.out.println((i + 1) + ". " + ocio[i]);
                    }

                    while (!confirmado2) {
                        localizacionPuntoDestino = scanner.nextLine();

                        if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            System.out.println("No pots triar el mateix lloc com a destinació que el d'origen. Torna a intentar.");
                        } else {

                            for (int i = 0; i < ocio.length; i++) {
                                if (ocio[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                    confirmado2 = true;
                                    System.out.println("Lloc vàlid, has escollit: " + localizacionPuntoDestino);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introdueix el nom de la localització...");
                            }
                        }
                    }

                    break;

                default:
                    System.out.println("Opció no vàlida. Si us plau, escull una opció entre 1 i 4.");
            }
        }
    }

    public static void OriginPointDestination() {  /**Metodo en ingles*/

        /**Variables de localización*/
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino = "";

        /**Variables booleanas*/
        boolean confirmado = false;
        boolean confirmado2 = false;

        /**Variable numérica*/
        int opcion;

        Scanner scanner = new Scanner(System.in);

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
                            System.out.println("Location not found by the system, please try again by introducing the name of the location...");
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

                    while (!confirmado2) {

                        localizacionPuntoDestino = scanner.nextLine();

                        if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            System.out.println("\n" +
                                    "You cannot choose the same place as your destination as your origin. Try again.");
                        } else {

                            for (int i = 0; i < lugaresHistoricos.length; i++) {
                                if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                    confirmado2 = true;
                                    System.out.println("Valid location, you have chosen: " + localizacionPuntoDestino);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Location not found by the system, please try again by introducing the name of the location...");
                            }
                        }
                    }

                    break;

                case 2:

                    System.out.println("Choose from the following options:");
                    for (int i = 0; i < zonasNaturales.length; i++) {
                        System.out.println((i + 1) + ". " + zonasNaturales[i]);
                    }

                    while (!confirmado2) {

                        localizacionPuntoOrigen = scanner.nextLine();

                        if (localizacionPuntoDestino.equalsIgnoreCase(localizacionPuntoOrigen)) {
                            System.out.println("\n" +
                                    "You cannot choose the same place as your destination as your origin. Try again.");
                        } else {

                            for (int i = 0; i < zonasNaturales.length; i++) {
                                if (zonasNaturales[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                    confirmado2 = true;
                                    System.out.println("Valid location, you have chosen: " + localizacionPuntoOrigen);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Location not found by the system, please try again by introducing the name of the location...");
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
                            System.out.println("\n" +
                                    "You cannot choose the same place as your destination as your origin. Try again.");
                        } else {

                            for (int i = 0; i < ocio.length; i++) {
                                if (ocio[i].equalsIgnoreCase(localizacionPuntoDestino)) {
                                    confirmado2 = true;
                                    System.out.println("Valid location, you have chosen: " + localizacionPuntoDestino);
                                    break;
                                }
                            }
                            if (!confirmado2) {
                                System.out.println("Location not found by the system, please try again by introducing the name of the location...");
                            }
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please choose an option between 1 and 4.");
            }
        }
    }
