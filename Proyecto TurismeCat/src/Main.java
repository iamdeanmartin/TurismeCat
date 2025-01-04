import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    }
    //METODO 2
    public static void PuntoOrigenDestino (String nombre) {//Metodo en Español

        //Variable String
        String localizacionPuntoOrigen = "";
        String localizacionPuntoDestino = "";

        //Variable Boleana
        boolean confirmado = false;
        boolean confirmado2 = false;

        Scanner scanner = new Scanner(System.in);

        //Ver como hacer para que al usuario no se le complique la introducción de la localización.

        String[] localizacionesBarcelona = { //Almacenamos las localizaciones aceptadas por el programa.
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

        System.out.println(nombre + "introduzca donde se encuentra ahora mismo...");

        while (!confirmado) { //El programa confirma que la localización se encuentra en la matriz
            localizacionPuntoOrigen = scanner.nextLine();
            boolean encontrado = false;
            for (int i = 0; i < localizacionesBarcelona.length; i++) {
                if (localizacionesBarcelona[i].equalsIgnoreCase(localizacionPuntoOrigen)) {
                    encontrado = true;
                    break;
                }
            }
            if (encontrado) {
                System.out.println("Lugar válido, has elegido" + localizacionPuntoOrigen);
                confirmado = true;
            } else {
                System.out.println("Lugar no encontrado por el sistema, inténtalo de nuevo...");
            }
        }
        System.out.println();
        System.out.println("Ahora introduzca a donde quiere ir...");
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
                System.out.println("Lugar válido, has elegido" + localizacionPuntoDestino);
                confirmado2 = true;
            } else {
                System.out.println("Lugar no encontrado por el sistema, intentelo de nuevo...");
            }
        }
    }
}