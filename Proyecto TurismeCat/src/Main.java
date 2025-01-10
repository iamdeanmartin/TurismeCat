public void main() {
}

//Metodo en catalan
public static void EleccioRider(String nom) {
    //Inicio Variables
    String Confirmacion = "";
    int[] ridersAleatorios = new int[3]; //Se almacenan los riders seleccionados por el random.

    //Final Variables

    //Inicio Metodo
    Scanner scanner = new Scanner(System.in);
    int opcion = 0;

    String[] Nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula", "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; // En este apartado definimos estáticamete los riders que habrán disponibles.
    String[] Descripciones = { //En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.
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
    double[] Valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3, 4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //Este último apartado otorga una puntuación a cada rider.

    Random rand = new Random(); //Debemos importar el random ya que queremos que cada vez que se inicie el programa se muestren diferentes riders para que el programa sea más realista.

    for (int i = 0; i < 3; i++) {
        int indice;
        boolean unico = false; //El bucle se asegura que el rider no se repita.
        while (!unico) {
            indice = rand.nextInt(Nombres.length);
            unico = true;
            for (int j = 0; j < i; j++) {
                if (ridersAleatorios[j] == indice) {
                    unico = false;
                    break;
                }
            }
            if (unico) {
                ridersAleatorios[i] = indice;
            }
        }
    }

    System.out.println("A continuació es mostraran diverses opcions. Indiqueu amb quin Rider voleu completar el vostre viatge...");
    System.out.print("Seleccioneu el número del rider que voleu triar (1-3): ");
    while (true) { //Este bucle es para la elección del rider.

        for (int j = 0; j < 3; j++) { //Con este bucle for se muestran los riders almacenados en el array con sus respectivas descripciones y valoraciones.
            int indice = ridersAleatorios[j];
            System.out.println("\n"+(j + 1) + ". " + Nombres[indice] + " \n- " + Descripciones[indice] + " \n- Valoració: " + Valoraciones[indice]);
        }

        while (opcion < 1 || opcion > 3) { //Nos aseguramos que el usuario introduce un valor válido.
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 3) {
                System.out.println("Opció no vàlida. Torneu-ho a intentar.");
            }
        }

        scanner.nextLine(); //Limpiamos el buffer para que el programa funcione.

        int indiceElegido = ridersAleatorios[opcion - 1];
        System.out.println("\nHeu triat a: " + Nombres[indiceElegido]);

        boolean confirmado = false;
        while (!confirmado) {
            System.out.println("Esteu segurs/es de la vostra elecció? (si/no): ");
            Confirmacion = scanner.nextLine();

            if (Confirmacion.equalsIgnoreCase("si")) { //Si escribe mayusculas o minusculas da igual el programa lo detecta igual.
                confirmado = true;  // Salimos del bucle de confirmación
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Heu cancel·lat l'elecció. Trieu novament.");
                opcion = 0;  // Reiniciamos la opción para permitir una nueva elección
                break;  // Volver a mostrar las opciones
            } else { //En el caso de que no se ingrese si o no se vuelve a repetir la confirmación.
                System.out.println("Si us plau, introduïu 'si' per confirmar o 'no' per cancel·lar.");
            }
        }

        if (confirmado) {
            break;
        }
    }
    //Final Metodo
}