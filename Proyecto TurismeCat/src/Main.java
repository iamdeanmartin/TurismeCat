
import java.util.Random;
import java.util.Scanner;
public class Main {
    /** El main ejecuta todo el programa.*/
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Variables String
        String nombre = "";

        //Variables Numéricas
        int opcion;

        //Variable Boleana
        boolean opcionValida = false;
        boolean nombreEncontrado = false;

        //Inicio Programa
        System.out.printf("Escoge el idioma que le corresponda / " +
                "Choose the language that corresponds to you (1-4):\n1.Catalán/Catalan...\n2.Español/Spanish...\n3.Inglés/English...\n4.Salir...\n");


        while (!opcionValida) {
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Benvingut a TurismeCat. Introdueix el teu nom si us plau...");
                        do {
                            nombre = scanner.nextLine();
                            if (nombre.equals("")) {
                                System.out.println("Introdueix un nom vàlid.");
                            } else {
                                nombreEncontrado = true;
                            }
                        } while (!nombreEncontrado);

                        //Llamada metodos
                        MenuPrincipalCatalan(nombre);
                        //Cerrada Metodos

                        opcionValida = true;
                        break;
                    case 2:

                        System.out.println("Bienvenido a TurismeCat. Introduce tu nombre por favor...");
                        do {
                            nombre = scanner.nextLine();
                            if (nombre.equals("")) {
                                System.out.println("Introduce un nombre válido.");
                            } else {
                                nombreEncontrado = true;
                            }
                        } while (!nombreEncontrado);

                        //LLamada métodos
                        MenuPrincipal(nombre);
                        //Cerrada Métodos

                        opcionValida = true;
                        break;
                    case 3:

                        System.out.println("Welcome to TurismeCat. Please enter your name...");
                        do {
                            nombre = scanner.nextLine();
                            if (nombre.equals("")) {
                                System.out.println("Introduce a valid name.");
                            } else {
                                nombreEncontrado = true;
                            }
                        } while (!nombreEncontrado);

                        //LLamada Metodos
                        InitialMenu(nombre);
                        //Cerrada Metodos

                        opcionValida = true;
                        break;
                    case 4:

                        MensajeDespedida(nombre);
                        opcionValida = true;
                        break;
                    default:

                        System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
                }
            } else {
                System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
                scanner.nextLine();
            }
        }
    }
    /**El Menu Principal permite al usuario elegir la opción y almacena el seguido del programa. */
    public static void MenuPrincipal(String nombre) {

        Scanner scanner = new Scanner(System.in);
        //Variable Numérica
        int opcion;

        //Variable Boleana
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Elige la opción deseada entre las disponibles (1-3):\n1.Viaje Planeado..." +
                    "\n2.Necesito recomendación...\n3.Salir...");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1:

                        PuntoOrigenDestino();
                        System.out.println();
                        RecomendacionVehiculo();
                        System.out.println();
                        EleccionRiders();
                        System.out.println();
                        MensajeDespedida(nombre);
                        opcionValida = true; //Cuando el valor es correcto actua como salida.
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
            } else {
            System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
            scanner.nextLine();
        }
        }
    }

    /**Método Menu principal en catalan*/
    public static void MenuPrincipalCatalan(String nombre) {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int opcion;

        //Variable Boleana
        boolean opcionValida = false;

        while (!opcionValida) {

            System.out.println("Tria l'opció desitjada entre les disponibles (1-3):\n1.Viatge planejat...\n" +
                    "2.Necessito recomanació... \n3.Sortir...  ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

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
            } else {
                System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
                scanner.nextLine();
            }
        }
    }

    /** Método Menú Principal en inglés. */
    public static void InitialMenu(String nombre) {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int opcion;

        //Variable Boleana
        boolean validOption = false;

        while (!validOption) {

            System.out.println("Choose the desired option from the available ones (1-3):\n1.Planned Trip...\n" +
                    "2.I need a recommendation... \n3.Exit...");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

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
            }else {
                System.out.println("Opción no válida. Vuelve a intentarlo... / Invalid option. Please try again...");
                scanner.nextLine();
            }
        }
    }

    /**+El método Punto Origen permite elegir al usuario donde se encuentra y donde quiere ir. */
    public static void PuntoOrigenDestino() {

        //Variables de localización
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino;

        //Variables booleanas
        boolean confirmado = false;
        boolean confirmado2 = false;

        //Variable numérica
        int opcion;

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

        while (!confirmado) { //Bucle para punto origen

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                switch (opcion) {
                    case 1:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]); //Se muestran todas las opciones del array (así en las 3 opciones).
                        }

                        while (!confirmado) {

                            localizacionPuntoOrigen = scanner.nextLine();

                            for (int i = 0; i < lugaresHistoricos.length; i++) {
                                if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                    confirmado = true; //Hace que salga de bucle de confirmación de localización.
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
            }  else {
                System.out.println("Opción no válida. Vuelve a intentarlo...");
                scanner.nextLine();
            }

                System.out.println("Ahora determina a dónde quieres ir. Escoge entre estas opciones:\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio\n4.Salir");

                while (!confirmado2) { //Bucle para punto destino.

                    if (scanner.hasNextInt()) {
                        opcion = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcion) {
                            case 1:

                                System.out.println("Escoge entre estas opciones:");
                                for (int i = 0; i < lugaresHistoricos.length; i++) {
                                    System.out.println(lugaresHistoricos[i]);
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
                                    System.out.println(zonasNaturales[i]);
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
                                    System.out.println(ocio[i]);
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
                    }  else {
                        System.out.println("Opción no válida. Vuelve a intentarlo...");
                        scanner.nextLine();
                    }
                }

        }
    }

    /** Método Punto Origen en Catalán. */
    public static void PuntOrigenDesti() {

        //Variables de localización
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino;

        //Variables booleanas
        boolean confirmado = false;
        boolean confirmado2 = false;

        //Variable numérica
        int opcion;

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

        System.out.println("A continuació se't mostraran uns filtres a triar.\nEscull un i determina en quina localització et trobes ara mateix (1-4):\n1.Llocs històrics\n2.Zones naturals\n3.Oci\n4.Sortir");

        while (!confirmado) {

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Escull entre aquestes opcions:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
            } else {
                System.out.println("Opció no vàlida. Torna-ho a intentar...");
                scanner.nextLine();
            }
        }

        System.out.println("Ara determina on vols anar. Escull entre aquestes opcions:\n1.Llocs històrics\n2.Zones naturals\n3.Oci\n4.Sortir");

        if (scanner.hasNextInt()) {
            opcion = scanner.nextInt();
            scanner.nextLine();

            while (!confirmado2) {

                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Escull entre aquestes opcions:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
        } else {
            System.out.println("Opció no vàlida. Torna-ho a intentar...");
            scanner.nextLine();
        }
    }

    /** Método Punto Origen en inglés. */
    public static void OriginPointDestination() {

        //Variables de localización
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino = "";

        //Variables booleanas
        boolean confirmado = false;
        boolean confirmado2 = false;

        //Variable numérica
        int opcion;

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


        System.out.println("The following filters will be shown. Choose one and determine where you are currently (1-4):\n1.Historical places\n2.Natural areas\n3.Leisure\n4.Exit");

        while (!confirmado) {

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Choose from the following options:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
            } else {
                System.out.println("Invalid option. Please try again...");
                scanner.nextLine();
            }
        }

        System.out.println("Now determine where you want to go. Choose from the following options:\n1.Historical places\n2.Natural areas\n3.Leisure\n4.Exit");

        while (!confirmado2) {

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("Choose from the following options:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
            } else {
                System.out.println("Invalid option. Please try again...");
                scanner.nextLine();
            }
        }
    }

    /** El método Punto Recomendación Destino permite al usuario introducir donde está y le recomienda donde ir. */
    public static void PuntoRecomendacionDestino(String nombre) {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int opcion;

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
        String localizacionPuntoOrigen = "";

        //Variable Boleana
        boolean confirmado = false;
        boolean opcionValida = false;

        System.out.println("A continuación se te mostrarán unos filtros a elegir.\nEscoge uno y determina en qué localización te encuentras ahora mismo (1-3):\n1.Lugares históricos\n2.Zonas naturales\n3.Ocio");


        while (!confirmado) {//Bucle para punto origen

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]); //Se muestran todas las opciones del array (así en las 3 opciones).
                        }

                        while (!confirmado) {

                            localizacionPuntoOrigen = scanner.nextLine();

                            for (int i = 0; i < lugaresHistoricos.length; i++) {
                                if (lugaresHistoricos[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                                    confirmado = true; //Hace que salga de bucle de confirmación de localización.
                                    System.out.println("Lugar válido, has elegido: " + localizacionPuntoOrigen);
                                    break;
                                }
                            }
                            if (!confirmado) {
                                System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introduce el nombre de la localización...");
                            }
                        }
                        break;
                    case 2:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < zonasNaturales.length; i++) {
                            System.out.println(zonasNaturales[i]);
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
                                System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introduce el nombre de la localización...");
                            }
                        }
                        break;
                    case 3:

                        System.out.println("Escoge entre estas opciones:");
                        for (int i = 0; i < ocio.length; i++) {
                            System.out.println(ocio[i]);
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
                                System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo e introduce el nombre de la localización...");
                            }
                        }
                        break;

                    default:
                        System.out.println("Opción no válida. Por favor, escoge una opción entre 1 y 4.");
                }
            } else {
                System.out.println("Opción no válida. Vuelve a intentarlo...");
                scanner.nextLine();
            }
        }


        while (!opcionValida) { //Permitimos que el usuario elija un filtro.
            System.out.println();
            System.out.println("Escoge entre estas opciones a donde prefieres ir:");
            System.out.println("1. Lugares históricos");
            System.out.println("2. Zonas naturales");
            System.out.println("3. Ocio");
            System.out.println("4. Salir");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); //Limpiamos el buffer.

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
                            } else if (respuesta.equalsIgnoreCase("no")) {
                                lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                                while (lugarHistorico.equalsIgnoreCase(localizacionPuntoOrigen)) { //Nos asguramos una segunda vez ya que sino se recomienda igual.
                                    lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];
                                }
                            } else {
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
                            } else if (respuesta.equalsIgnoreCase("no")) {
                                zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                                while (zonaNatural.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                    zonaNatural = zonasNaturales[new Random().nextInt(zonasNaturales.length)];
                                }
                            } else {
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
                            } else if (respuesta.equalsIgnoreCase("no")) {
                                lugarOcio = ocio[new Random().nextInt(ocio.length)];
                                while (lugarOcio.equalsIgnoreCase(localizacionPuntoOrigen)) {
                                    lugarOcio = ocio[new Random().nextInt(ocio.length)];
                                }
                            } else {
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
            } else {
                System.out.println("Opción no válida. Vuelve a intentarlo...");
                scanner.nextLine();

            }
        }
    }

    /** Método Punto Recomendación Destino en catalán. */
    public static void PuntRecomendacioDesti(String nom) {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int opcion;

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
        String localizacionPuntoOrigen = "";


        //Variable Boleana
        boolean confirmado = false;
        boolean opcionValida = false;

        System.out.println("A continuació se't mostraran uns filtres a triar.\nEscull un i determina en quina localització et trobes ara mateix (1-3):\n1.Llocs històrics\n2.Zones naturals\n3.Oci\n4.Sortir");

        opcion = scanner.nextInt();

        while (!confirmado) {

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Escull entre aquestes opcions:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introudeix el nom de la localització...");
                            }
                        }
                        break;
                    case 2:

                        System.out.println("Escull entre aquestes opcions:");
                        for (int i = 0; i < zonasNaturales.length; i++) {
                            System.out.println(zonasNaturales[i]);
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
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou i introudeix el nom de la localització...");
                            }
                        }
                        break;
                    case 3:

                        System.out.println("Escull entre aquestes opcions:");
                        for (int i = 0; i < ocio.length; i++) {
                            System.out.println(ocio[i]);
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
                                System.out.println("Lloc no trobat pel sistema, intenta-ho de nou...");
                            }
                        }
                        break;

                    default:
                        System.out.println("Opció no vàlida. Si us plau, escull una opció entre 1 i 4.");
                }
            } else {
                System.out.println("Opció no vàlida. Si us plau torna-ho a intentar...");
                scanner.nextLine();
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

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        String lugarHistorico = lugaresHistoricos[new Random().nextInt(lugaresHistoricos.length)];

                        //Asegurarse de que el lugar recomendado no sea el mismo que el de origen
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
            } else {
                System.out.println("Opció no vàlida. Torna-ho a intentar...");
                scanner.nextLine();
            }
        }
    }

    /** Método Punto Recomendación Destino en inglés. */
    public static void RecomendationDestinationPoint(String name) {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int opcion;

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
        String localizacionPuntoOrigen = "";

        //Variable Boleana
        boolean confirmado = false;
        boolean opcionValida = false;


        System.out.println("The following filters will be shown. Choose one and determine where you are currently (1-4):\n1.Historical places\n2.Natural areas\n3.Leisure\n4.Exit");

        opcion = scanner.nextInt();

        while (!confirmado) {

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:

                        System.out.println("Choose from the following options:");
                        for (int i = 0; i < lugaresHistoricos.length; i++) {
                            System.out.println(lugaresHistoricos[i]);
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
                            System.out.println(zonasNaturales[i]);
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
                            System.out.println(ocio[i]);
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
            } else {
                System.out.println("Invalid option. Please try again...");
                scanner.nextLine();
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

            if (scanner.hasNextInt()) {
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
            } else {
                System.out.println("Invalid option. Please try again...");
                scanner.nextLine();
            }
        }
    }

    /** El método Hora Actual permite al usuario introuducir la hora en la que se solicita el servicio. */
    public static boolean HoraActual() {
        //Es necesario que sea boolean ya que necesitamos devolver la variable en el código más adelante.

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int hora;
        double incrementoNocturnidad = 2.63; /**Se almacena el extra por nocturnidad*/

        //Variable Boleana
        boolean horaCorrecta = false; /**Conifirmación hora correcta*/
        boolean extraNoche = false;

        System.out.println("Por favor, introduce la hora de la petición del servicio...");

        do {
            if (scanner.hasNextInt()) {
                hora = scanner.nextInt();
                scanner.nextLine();

                if (hora > 23 || hora < 0) {
                    System.out.println("¡¡La hora introducida es incorrecta!! Vuelve a intentarlo...");
                } else if (hora >= 22 || hora < 6) {
                    horaCorrecta = true;
                    extraNoche = true;
                    System.out.println("Se agregarán " + incrementoNocturnidad + "$ debido al plus de nocturnidad...");
                } else {
                    System.out.println("No se te aplicará la tarifa nocturna...");
                    horaCorrecta = true;
                }

            }  else {
            System.out.println("¡¡La hora introducida es incorrecta!! Vuelve a intentarlo solo poniendo la hora...");
            scanner.nextLine();
            }
        } while (!horaCorrecta);

        return extraNoche;
    }

    /** Método Hora Actual en catalán. */
    public static boolean HoraActualCatala() {

        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int hora;
        double incrementoNocturnitat = 2.63;

        //Variable Boleana
        boolean horaCorrecta = false;
        boolean extraNoche = false;

        System.out.println("Si us plau, introdueix la hora de la sol·licitud del servei...");

        do {
            if (scanner.hasNextInt()) {
                hora = scanner.nextInt();
                scanner.nextLine();

                if (hora > 23 || hora < 0) {
                    System.out.println("¡¡L'hora introduïda és incorrecta!! Torna-ho a intentar...");
                } else if (hora >= 22 || hora < 6) {
                    horaCorrecta = true;
                    extraNoche = true;
                    System.out.println("S'hi afegiràn " + incrementoNocturnitat + "$ degut al plus de nocturnitat...");
                } else {
                    System.out.println("No s'aplicarà la tarifa nocturna...");
                    horaCorrecta = true;
                }

            }  else {
                System.out.println("¡¡L'hora introduïda és incorrecta!! Torna a intentar-ho possant només l'hora...");
                scanner.nextLine();
            }
        } while (!horaCorrecta);

        return extraNoche;

    }

    /** Método Hora Actual en inglés. */
    public static boolean ActualTime() {
        Scanner scanner = new Scanner(System.in);

        //Variable Numérica
        int hour;
        double nightTimeIncrease = 2.63;

        //Variable Boleana
        boolean correctHour = false;
        boolean extraNoche = false;

        System.out.println("Please enter the time of the service request...");

        do {
            if (scanner.hasNextInt()) {
                hour = scanner.nextInt();
                scanner.nextLine();

                if (hour > 23 || hour < 0) { //La condición verifica si el valor de la hora es incorrecto.
                    System.out.println("!!The entered hour is incorrect!! Please try again...");
                } else if (hour >= 22 || hour < 6) { //Esto muestra el incremento por nocturnidad.
                    correctHour = true;
                    extraNoche = true;
                    System.out.println("An additional " + nightTimeIncrease + "$ will be added due to the night time surcharge...");
                } else { //Condición para una hora que no se considera como hora nocturna.
                    System.out.println("No night time surcharge will apply...");
                    correctHour = true;
                }
            } else {
                System.out.println("!!The entered hour is incorrect!! Please try again entering only the hour...");
                scanner.nextLine();
            }
        } while (!correctHour);

        return extraNoche;

    }

    /** Método Recomendación Vehículo en catalán. */
    public static void RecomenacioVehicle() {
        Scanner scanner = new Scanner(System.in);

        //Variables Numéricas
        double[] precioBase = {4.06, 4.12, 4.27, 4.39, 4.40, 4.54, 4.67, 4.71, 4.82, 4.95, 5.00};
        int opcion;
        int indiceElegido;
        double extraComfort = 9;
        double extraEco = 7;
        double extraXL = 15;
        double extraPremium = 20;
        double extraInclusivo = 12;
        double plusNocturnidad = 2.63;
        double extraSeleccionado; //Aquí según lo elegido se le agrega a la variable un valor para luego la muestra de información por pantalla.
        double total; //Se almacena la totalidad del precio

        //Variable String
        String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
        String confirmacion;

        //Variable boleana
        boolean confirmado = false;
        boolean extraNoche = HoraActualCatala();

        Random random = new Random(); //Permite generar números aleatorios

        System.out.println();

        System.out.println("Escull amb quin vehicle vols viatjar (1-5):");

        while (!confirmado) {

            total = 0;
            opcion = 0;
            extraSeleccionado = 0;

            double precioBaseAleatorio = precioBase[random.nextInt(precioBase.length)]; //Necesitamos esta linea para que se agregue un valor aleatorio al precio base.


            //Debemos usar este recurso de redondeo al precio no optimizar el "sout" y llegar a mostrar por pantalla números con 10 dígitos debido a los decimales.


            double precioComfort = Math.round((precioBaseAleatorio + extraComfort) * 100.0) / 100.0;
            double precioEco = Math.round((precioBaseAleatorio + extraEco) * 100.0) / 100.0;
            double precioXL = Math.round((precioBaseAleatorio + extraXL) * 100.0) / 100.0;
            double precioPremium = Math.round((precioBaseAleatorio + extraPremium) * 100.0) / 100.0;
            double precioInclusivo = Math.round((precioBaseAleatorio + extraInclusivo) * 100.0) / 100.0;

            System.out.println("1. Comfort " + precioComfort + "$");
            System.out.println("2. Eco " + precioEco + "$");
            System.out.println("3. XL (Amb capacitat màxima per a 8 persones) " + precioXL + "$");
            System.out.println("4. Premium " + precioPremium + "$");
            System.out.println("5. Inclusiu (Habilitat per a persones amb mobilitat reduïda) " + precioInclusivo + "$");

                while (opcion < 1 || opcion > 5) { //Validación para asegurar que el usuario elige una opción válida.
                    if (scanner.hasNextInt()) {
                        opcion = scanner.nextInt();
                        scanner.nextLine();
                        if (opcion < 1 || opcion > 5) {
                            System.out.println("Opció no vàlida. Torna-ho a intentar...");
                        }
                    }  else {
                        System.out.println("Opció no vàlida. Torna-ho a intentar...");
                        scanner.nextLine();
                    }
                }

            scanner.nextLine();

            indiceElegido = opcion - 1;

            switch (indiceElegido) { //Esto muestra el precio de cada opición cuando el usuario ya ha elegido vehículo.
                case 0: //Comfort
                    extraSeleccionado = extraComfort;
                    break;
                case 1: //Eco
                    extraSeleccionado = extraEco;
                    break;
                case 2: //XL
                    extraSeleccionado = extraXL;
                    break;
                case 3: //Premium
                    extraSeleccionado = extraPremium;
                    break;
                case 4: //Inclusivo
                    extraSeleccionado = extraInclusivo;
                    break;
            }

            if (extraNoche) {
                total += plusNocturnidad;
            }

            total += precioBaseAleatorio;
            total += extraSeleccionado;

            total = Math.round(total * 100.0) / 100.0;

            if (extraNoche) { //Si hay extraNoche se muestra con un mensaje extra.
                indiceElegido = opcion - 1;
                System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBaseAleatorio +
                        "$\nPreu opció.......... " + extraSeleccionado + "$\nPreu Nocturnitat.......... " + plusNocturnidad +
                        "$\nTotal.......... " + total + "$");
            } else {
                indiceElegido = opcion - 1;
                System.out.println("\nHas escollit viatjar amb l'opció: " + vehiculos[indiceElegido] + "\nPreu Base.......... " + precioBaseAleatorio +
                        "$\nPreu opció.......... " + extraSeleccionado + "$\nTotal.......... " + total + "$");

            }

            //El usuario confirma que sigue queriendo dicha opción.
            System.out.println("Estàs segur/a de la teva elecció? (si/no): ");
            while (!confirmado) {
                confirmacion = scanner.nextLine();
                if (confirmacion.equalsIgnoreCase("si")) { //Esta propiedad permite que la lectura de la palabra siempre sea correcta.
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("Has cancel·lat l'elecció. Torna a escollir...");
                    break;
                } else {
                    System.out.println("Si us plau, escriu 'si' per confirmar o 'no' per cancel·lar...");
                }
            }
        }
    }

    /** Método Recomendación Vehículo en inglés. */
    public static void vehicleRecomendation() {
        Scanner scanner = new Scanner(System.in);

        //Variables Numéricas
        int opcion;
        double[] precioBase = {4.06, 4.12, 4.27, 4.39, 4.40, 4.54, 4.67, 4.71, 4.82, 4.95, 5.00};
        int indiceElegido;
        int extraComfort = 9;
        int extraEco = 7;
        int extraXL = 15;
        int extraPremium = 20;
        int extraInclusivo = 12;
        double plusNocturnidad = 2.63;
        double total;
        double extraSeleccionado;

        //Variables String
        String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
        String confirmacion;

        //Variable boleana
        boolean confirmado = false;
        boolean extraNoche = ActualTime();

        Random random = new Random();

        System.out.println();

        System.out.println("Choose the vehicle you want to travel with (1-5):");

        while (!confirmado) {

            total = 0;
            opcion = 0;
            extraSeleccionado = 0;

            double precioBaseAleatorio = precioBase[random.nextInt(precioBase.length)];

            double precioComfort = Math.round((precioBaseAleatorio + extraComfort) * 100.0) / 100.0;
            double precioEco = Math.round((precioBaseAleatorio + extraEco) * 100.0) / 100.0;
            double precioXL = Math.round((precioBaseAleatorio + extraXL) * 100.0) / 100.0;
            double precioPremium = Math.round((precioBaseAleatorio + extraPremium) * 100.0) / 100.0;
            double precioInclusivo = Math.round((precioBaseAleatorio + extraInclusivo) * 100.0) / 100.0;

            System.out.println("1. Comfort " + (precioComfort) + "$");
            System.out.println("2. Eco " + (precioEco) + "$");
            System.out.println("3. XL (With maximum capacity for 8 people) " + (precioXL) + "$");
            System.out.println("4. Premium " + (precioPremium) + "$");
            System.out.println("5. Inclusive (Accessible for people with reduced mobility) " + (precioInclusivo) + "$");

            while (opcion < 1 || opcion > 5) {
                if (scanner.hasNextInt()) {
                    opcion = scanner.nextInt();
                    scanner.nextLine();
                    if (opcion < 1 || opcion > 5) {
                        System.out.println("Invalid option. Please try again...");
                    }
                }  else {
                    System.out.println("Invalid option. Please try again...");
                    scanner.nextLine();
                }
            }

            scanner.nextLine();

            indiceElegido = opcion - 1;

            switch (indiceElegido) {
                case 0:
                    extraSeleccionado = extraComfort;
                    break;
                case 1:
                    extraSeleccionado = extraEco;
                    break;
                case 2:
                    extraSeleccionado = extraXL;
                    break;
                case 3:
                    extraSeleccionado = extraPremium;
                    break;
                case 4:
                    extraSeleccionado = extraInclusivo;
                    break;
            }

            if (extraNoche) {
                total += plusNocturnidad;
            }

            total += precioBaseAleatorio;
            total += extraSeleccionado;

            total = Math.round(total * 100.0) / 100.0;

            if (extraNoche) {
                indiceElegido = opcion - 1;

                System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                        + "\nBase price.......... " + precioBaseAleatorio + "$\nOption price.......... "
                        + extraSeleccionado + "$\nNight surcharge.......... " + plusNocturnidad + "$\nTotal.......... " + total + "$");
            } else {
                indiceElegido = opcion - 1;

                System.out.println("\nYou have chosen to travel with the option: " + vehiculos[indiceElegido]
                        + "\nBase price.......... " + precioBaseAleatorio + "$\nOption price.......... "
                        + extraSeleccionado + "$\nTotal.......... " + total + "$");

            }

            System.out.println("Are you sure about your choice? (yes/no): ");

            while (!confirmado) {
                confirmacion = scanner.nextLine();
                if (confirmacion.equalsIgnoreCase("yes")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("You have canceled your choice. Please choose again...");
                    break;
                } else {
                    System.out.println("Please, type 'yes' to confirm or 'no' to cancel...");
                }
            }
        }
    }

    /** El método Recomendación Vehículo le da la opción al usuario de elegir el vehículo para efectuar el viaje. */
    public static void RecomendacionVehiculo() {

        Scanner scanner = new Scanner(System.in);

        //Variables Numéricas
        int opcion;
        double[] precioBase = {4.06, 4.12, 4.27, 4.39, 4.40, 4.54, 4.67, 4.71, 4.82, 4.95, 5.00};
        int indiceElegido;
        int extraComfort = 9;
        int extraEco = 7;
        int extraXL = 15;
        int extraPremium = 20;
        int extraInclusivo = 12;
        double plusNocturnidad = 2.63;
        double extraSeleccionado;
        double total;

        //Variables String
        String[] vehiculos = {"Comfort", "Eco", "XL", "Premium", "Inclusivo"};
        String confirmacion;

        //Variable Boleana
        boolean confirmado = false;
        boolean extraNoche = HoraActual(); //En esta línea se hace la llamada a la introducción de la hora del servicio.

        Random random = new Random();

        System.out.println();

        System.out.println("Escoge con qué vehículo quieres viajar (1-5):");

        while (!confirmado) {

            //Reinicia el total cada vez que el usuario tenga que hacer una nueva elección
            total = 0;
            opcion = 0;
            extraSeleccionado = 0;

            double precioBaseAleatorio = precioBase[random.nextInt(precioBase.length)];

            double precioComfort = Math.round((precioBaseAleatorio + extraComfort) * 100.0) / 100.0;
            double precioEco = Math.round((precioBaseAleatorio + extraEco) * 100.0) / 100.0;
            double precioXL = Math.round((precioBaseAleatorio + extraXL) * 100.0) / 100.0;
            double precioPremium = Math.round((precioBaseAleatorio + extraPremium) * 100.0) / 100.0;
            double precioInclusivo = Math.round((precioBaseAleatorio + extraInclusivo) * 100.0) / 100.0;

            System.out.println("1. Comfort " + (precioComfort) + "$");
            System.out.println("2. Eco " + (precioEco) + "$");
            System.out.println("3. XL (Con capacidad máxima para 8 personas) " + (precioXL) + "$");
            System.out.println("4. Premium " + (precioPremium) + "$");
            System.out.println("5. Inclusivo (Habilitado para gente con movilidad reducida) " + (precioInclusivo) + "$");

            while (opcion < 1 || opcion > 5) {
                if (scanner.hasNextInt()) {
                    opcion = scanner.nextInt();
                    scanner.nextLine();
                    if (opcion < 1 || opcion > 5) {
                        System.out.println("Opción no válida. Intenta de nuevo...");
                    }
                } else {
                    System.out.println("Opción no válida. Vuelve a intentarlo...");
                    scanner.nextLine();
                }
            }

            scanner.nextLine();

            indiceElegido = opcion - 1;

            switch (indiceElegido) {
                case 0:
                    extraSeleccionado = extraComfort;
                    break;
                case 1:
                    extraSeleccionado = extraEco;
                    break;
                case 2:
                    extraSeleccionado = extraXL;
                    break;
                case 3:
                    extraSeleccionado = extraPremium;
                    break;
                case 4:
                    extraSeleccionado = extraInclusivo;
                    break;
            }

            //Si es de noche, agregar el extra por nocturnidad
            if (extraNoche) {
                total += plusNocturnidad;
            }

            //Agregar el precio base y el precio del extra seleccionado.
            total += precioBaseAleatorio;
            total += extraSeleccionado;

            //Redondeamos a dos decimales sin usar métodos ni clases no permitidas.
            total = Math.round(total * 100.0) / 100.0;

            //Mostrar el desglose del precio.
            if (extraNoche) {
                System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                        "\nPrecio Base.......... " + precioBaseAleatorio + "$" +
                        "\nPrecio opción.......... " + extraSeleccionado + "$" +
                        "\nPrecio Nocturnidad.......... " + plusNocturnidad + "$" +
                        "\nTotal.......... " + total + "$");
            } else {
                System.out.println("\nHas elegido viajar con la opción: " + vehiculos[indiceElegido] +
                        "\nPrecio Base.......... " + precioBaseAleatorio + "$" +
                        "\nPrecio opción.......... " + extraSeleccionado + "$" +
                        "\nTotal.......... " + total + "$");
            }

            //Preguntar si el usuario está seguro.
            System.out.println("¿Estás seguro/a de tu elección? (si/no): ");

            while (!confirmado) {
                confirmacion = scanner.nextLine();
                if (confirmacion.equalsIgnoreCase("si")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("Has cancelado la elección. Elige nuevamente...");
                    break;  //Si cancela, vuelve a comenzar el ciclo y reinicia el total.
                } else {
                    System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar...");
                }
            }
        }
    }

    /** El método elección rider le da la opción al usuario de elegir que conductor conducirá el coche. */
    public static void EleccionRiders() {

        Random Aleatorio = new Random(); //Aleatorizamos el programa para que parezca mas realista.

        //Variable String
        String confirmacion;
        String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula", "Pau", "Biel",
                "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; //En este apartado definimos estáticamete los riders que habrán disponibles.
        String[] descripciones = { //En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.
                "Graduado en la Universidad de Barcelona, amante de la ciudad y con un gran sentido del humor.",
                "Le gusta estar rodeado de sus seres queridos y consigue que los viajes de larga duración se hagan más amenos.",
                "Amante del deporte, le gusta invertir su tiempo en conocer sobre el mundo del fútbol y sus curiosidades.",
                "Aficionado al cine de acción y las aventuras al aire libre, le encanta conocer nuevos destinos.",
                "Diseñadora gráfica freelance, le apasiona el arte y la fotografía. Siempre busca capturar momentos únicos.",
                "Fanática de la tecnología y los gadgets, disfruta investigando sobre nuevos dispositivos y aplicaciones.",
                "De espíritu tranquilo y relajado, disfruta de la naturaleza y de los viajes largos por carretera.",
                "Estudiante de arquitectura, le fascinan los edificios modernos y las soluciones innovadoras.",
                "Amante de la música y el rock, disfruta descubriendo nuevos grupos y asistiendo a conciertos.",
                "Aventurera empedernida, siempre en busca de nuevos retos y experiencias extremas.",
                "Psicóloga con una gran pasión por ayudar a las personas a alcanzar su máximo potencial.",
                "Estudioso del cine clásico, disfruta de los documentales y las películas independientes.",
                "Chef en formación, amante de la cocina internacional y de experimentar con nuevos ingredientes.",
                "Músico y compositor, le encanta crear melodías y cantar en su tiempo libre.",
                "Fotógrafo profesional, se dedica a capturar momentos especiales y a compartir su arte."
        };

        //Variable Numérica
        int[] ridersAleatorios = new int[3]; //Se almacenan los riders seleccionados por el random.
        int opcion = 0;
        double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3,
                4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //Este último apartado otorga una puntuación a cada rider.

        //Variable Boleana
        boolean confirmado = false;

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) { //Nos aseguramos que ningun rider se repita.
            int indice;
            boolean unico = false;
            while (!unico) {
                indice = Aleatorio.nextInt(nombres.length);
                boolean repetido = false;
                for (int j = 0; j < i; j++) {
                    if (ridersAleatorios[j] == indice) {
                        repetido = true;
                        break;
                    }
                }
                if (!repetido) {
                    ridersAleatorios[i] = indice;
                    unico = true;
                }
            }
        }


        System.out.println("A continuación se te mostrarán diversas opciones. Indica con qué Rider deseas completar tu viaje...");

        System.out.print("Selecciona el número del rider que quieres elegir (1-3): ");

        while (true) { //Se elije un rider.

                for (int j = 0; j < 3; j++) {
                    int indice = ridersAleatorios[j];
                    System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Valoración: " + valoraciones[indice]);
                }

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                while (opcion < 1 || opcion > 3) { //Control de errores para la elección del rider.
                    opcion = scanner.nextInt();
                    if (opcion < 1 || opcion > 3) {
                        System.out.println("Opción no válida. Intenta de nuevo...");
                    }
                }

                scanner.nextLine(); //Limpiamos el buffer para que el programa funcione.

                int indiceElegido = ridersAleatorios[opcion - 1];

                System.out.println("\nHas elegido a: " + nombres[indiceElegido]);

                while (!confirmado) {
                    System.out.println("¿Estás seguro/A de su elección? (si/no): ");
                    confirmacion = scanner.nextLine();
                    if (confirmacion.equalsIgnoreCase("si")) {
                        confirmado = true;
                    } else if (confirmacion.equalsIgnoreCase("no")) {
                        System.out.println("Has cancelado la elección. Elige nuevamente...");
                        opcion = 0;  //Reiniciamos la opción para permitir una nueva elección.
                        break;
                    } else {
                        System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar.");
                    }
                }
                if (confirmado) {
                    break;
                }
            } else {
            System.out.println("Opción no válida. Vuelve a intentarlo...");
            scanner.nextLine();
            }
        }
    }

    /** Método Elección Rider en catalán. */
    public static void EleccioRider() {


        Random Aleatorio = new Random(); //Aleatorizamos el programa para que parezca mas realista.

        //Variable String
        String confirmacion;
        String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía",
                "Paula", "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; //En este apartado definimos estáticamete los riders que habrán disponibles.
        String[] descripciones = { //En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.
                "Graduat a la Universitat de Barcelona, amant de la ciutat i amb un gran sentit de l'humor.",
                "Li agrada estar envoltat dels seus éssers estimats i aconsegueix que els viatges de llarga durada siguin més amens.",
                "Amant de l'esport, li agrada invertir el seu temps a conèixer sobre el món del futbol i les seves curiositats.",
                "Aficionat al cinema d'acció i les aventures a l'aire lliure, li encanta conèixer nous destins.",
                "Dissenyadora gràfica freelance, li apassiona l'art i la fotografia. Sempre busca capturar moments únics.",
                "Fanàtica de la tecnologia i els gadgets, gaudeix investigant sobre nous dispositius i aplicacions.",
                "De caràcter tranquil i relaxat, gaudeix de la natura i dels viatges llargs per carretera.",
                "Estudiant d'arquitectura, li fascinen els edificis moderns i les solucions innovadores.",
                "Amant de la música i el rock, gaudeix descobrint nous grups i assistint a concerts.",
                "Aventurera empedernida, sempre en recerca de nous reptes i experiències extremes.",
                "Psicòloga amb una gran passió per ajudar les persones a assolir el seu màxim potencial.",
                "Estudiós del cinema clàssic, gaudeix dels documentals i les pel·lícules independents.",
                "Cuiner en formació, amant de la cuina internacional i d'experimentar amb nous ingredients.",
                "Músic i compositor, li encanta crear melodies i cantar en el seu temps lliure.",
                "Fotògraf professional, es dedica a capturar moments especials i a compartir el seu art."
        };

        //Variable Numérica
        int opcion = 0;
        int[] ridersAleatorios = new int[3];
        double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3, 4.7,
                3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //Este último apartado otorga una puntuación a cada rider.

        //Variable Boleana
        boolean confirmado = false;

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) { //Nos aseguramos que ningun rider se repita.
            int indice;
            boolean unico = false;
            while (!unico) {
                indice = Aleatorio.nextInt(nombres.length);
                boolean repetido = false;
                for (int j = 0; j < i; j++) {
                    if (ridersAleatorios[j] == indice) {
                        repetido = true;
                        break;
                    }
                }
                if (!repetido) {
                    ridersAleatorios[i] = indice;
                    unico = true;
                }
            }
        }

        System.out.println("A continuació es mostraran diverses opcions. Indiqueu amb quin Rider voleu completar el vostre viatge...");

        System.out.print("Seleccioneu el número del rider que voleu triar (1-3): ");

        while (true) { //Se elije un rider

            for (int j = 0; j < 3; j++) {
                int indice = ridersAleatorios[j];
                System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Valoració: " + valoraciones[indice]);
            }

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                while (opcion < 1 || opcion > 3) { //Control de errores para la elección del rider.
                    opcion = scanner.nextInt();
                    if (opcion < 1 || opcion > 3) {
                        System.out.println("Opció no vàlida. Torneu-ho a intentar.");
                    }
                }

                scanner.nextLine(); //Limpiamos el buffer para que el programa funcione.

                int indiceElegido = ridersAleatorios[opcion - 1];

                System.out.println("\nHeu triat a: " + nombres[indiceElegido]);


                while (!confirmado) {
                    System.out.println("Esteu segurs/es de la vostra elecció? (si/no): ");
                    confirmacion = scanner.nextLine();

                    if (confirmacion.equalsIgnoreCase("si")) {
                        confirmado = true;
                    } else if (confirmacion.equalsIgnoreCase("no")) {
                        System.out.println("Heu cancel·lat l'elecció. Trieu novament.");
                        opcion = 0;  //Reiniciamos la opción para permitir una nueva elección.
                        break;
                    } else {
                        System.out.println("Si us plau, introduïu 'si' per confirmar o 'no' per cancel·lar.");
                    }
                }
                if (confirmado) {
                    break;
                }
            } else {
                System.out.println("Opció no vàlida. Torna-ho a intentar...");
                scanner.nextLine();
            }
        }
    }

    /** Método Elección Rider en inglés. */
    public static void RiderChoice() {

        Random Aleatorio = new Random();//Aleatorizamos el programa para que parezca mas realista.

        //Variable String
        String confirmacion;
        String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula",
                "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; //In this part we define the available riders statically.
        String[] descripciones = { //In this part we define their characteristics so the user has more decision power in choosing their rider.
                "Graduated from the University of Barcelona, a city lover with a great sense of humor.",
                "Loves being surrounded by loved ones and makes long trips more enjoyable.",
                "A sports fan, enjoys spending time learning about football and its trivia.",
                "A fan of action movies and outdoor adventures, loves exploring new destinations.",
                "Freelance graphic designer, passionate about art and photography. Always looking to capture unique moments.",
                "Tech enthusiast, loves researching new gadgets and applications.",
                "Has a calm and relaxed spirit, enjoys nature and long road trips.",
                "Architecture student, fascinated by modern buildings and innovative solutions.",
                "A music and rock lover, enjoys discovering new bands and attending concerts.",
                "A true adventurer, always in search of new challenges and extreme experiences.",
                "Psychologist with a passion for helping people reach their full potential.",
                "A cinema classic enthusiast, loves documentaries and independent films.",
                "Aspiring chef, loves international cuisine and experimenting with new ingredients.",
                "Musician and composer, enjoys creating melodies and singing in his free time.",
                "Professional photographer, dedicated to capturing special moments and sharing his art."
        };

        //Variable Numérica
        int[] ridersAleatorios = new int[3];
        int opcion = 0;
        double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3,
                4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //The last part assigns a rating to each rider.

        //Variable Boleana.
        boolean confirmado = false;

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) { //Nos aseguramos que ningun rider se repita.
            int indice;
            boolean unico = false;
            while (!unico) {
                indice = Aleatorio.nextInt(nombres.length);
                boolean repetido = false;
                for (int j = 0; j < i; j++) {
                    if (ridersAleatorios[j] == indice) {
                        repetido = true;
                        break;
                    }
                }
                if (!repetido) {
                    ridersAleatorios[i] = indice;
                    unico = true;
                }
            }
        }

        System.out.println("The following options will be shown. Please select which rider you would like to complete your trip...");

        System.out.print("Select the number of the rider you wish to choose (1-3): ");

        while (true) {
            for (int j = 0; j < 3; j++) {
                int indice = ridersAleatorios[j];
                System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Rating: " + valoraciones[indice]);
            }

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();

                while (opcion < 1 || opcion > 3) { //Control de errores para la elección del rider.
                    opcion = scanner.nextInt();
                    if (opcion < 1 || opcion > 3) {
                        System.out.println("Invalid option. Please try again.");
                        scanner.nextLine();
                    }
                }

                scanner.nextLine(); //Limpiamos el buffer para que el programa funcione.

                int indiceElegido = ridersAleatorios[opcion - 1];

                System.out.println("\nYou have chosen: " + nombres[indiceElegido]);

                while (!confirmado) {
                    System.out.println("Are you sure about your choice? (yes/no): ");
                    confirmacion = scanner.nextLine();

                    if (confirmacion.equalsIgnoreCase("yes")) {
                        confirmado = true;
                    } else if (confirmacion.equalsIgnoreCase("no")) {
                        System.out.println("You have canceled the choice. Please choose again.");
                        opcion = 0;   //Reiniciamos la opción para permitir una nueva elección.
                        break;
                    } else {
                        System.out.println("Please enter 'yes' to confirm or 'no' to cancel.");
                    }
                }
                if (confirmado) {
                    break;
                }
            } else {
            System.out.println("Invalid option. Please try again...");
            scanner.nextLine();
        }
        }
    }

    /** El método de Mensaje Despedida finaliza el programa despidiendose del usuario. */
    public static void MensajeDespedida(String nombre) {

        System.out.println("Muchísimas gracias por haber trabajado con nosotros " + nombre + ".\nEsperamos volver a proporcionarle nuestros servicios muy pronto...");

    }

    /** Método Mensaje Despedida en catalán. */
    public static void MissatgeAcomiadament(String nombre) {

        System.out.println("Moltes gràcies per haver treballat amb nosaltres " + nombre + ".\nEsperem poder tornar a proporcionar-li els nostres serveis molt aviat...");

    }

    /** Método Mensaje Despedida en inglés. */
    public static void MessageFarewell(String nombre) {

        System.out.println("Thank you very much for working with us " + nombre + ".\nWe hope to provide you with our services again very soon...");

    }
}
