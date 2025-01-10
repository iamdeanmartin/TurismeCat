public void main() {
}
public static void EleccioRider() { /**Metodo en catalan*/


    Random Aleatorio = new Random(); /**Aleatorizamos el programa para que parezca mas realista*/

    //Variable String
    String confirmacion;
    String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía",
            "Paula", "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; /**En este apartado definimos estáticamete los riders que habrán disponibles.*/
    String[] descripciones = { /**En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.*/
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

    /**Variable Numérica*/
    int opcion = 0;
    int[] ridersAleatorios = new int[3];
    double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3, 4.7,
            3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; /**Este último apartado otorga una puntuación a cada rider.*/

    /**Variable Boleana*/
    boolean confirmado = false;

    Scanner scanner = new Scanner(System.in);

    for (int i = 0; i < 3; i++) { /**Nos aseguramos que ningun rider se repita*/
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

    while (true) { /**Se elije un rider*/

        for (int j = 0; j < 3; j++) {
            int indice = ridersAleatorios[j];
            System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Valoració: " + valoraciones[indice]);
        }

        while (opcion < 1 || opcion > 3) { /*Control de errores para la elección del rider/
                opcion = scanner.nextInt();
                if (opcion < 1 || opcion > 3) {
                    System.out.println("Opció no vàlida. Torneu-ho a intentar.");
                }
            }

            scanner.nextLine(); /**Limpiamos el buffer para que el programa funcione.*/

            int indiceElegido = ridersAleatorios[opcion - 1];

            System.out.println("\nHeu triat a: " + nombres[indiceElegido]);


            while (!confirmado) {
                System.out.println("Esteu segurs/es de la vostra elecció? (si/no): ");
                confirmacion = scanner.nextLine();

                if (confirmacion.equalsIgnoreCase("si")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("Heu cancel·lat l'elecció. Trieu novament.");
                    opcion = 0;  /**Reiniciamos la opción para permitir una nueva elección*/
                    break;
                } else {
                    System.out.println("Si us plau, introduïu 'si' per confirmar o 'no' per cancel·lar.");
                }
            }
            if (confirmado) {
                break;
            }
        }
    }
}