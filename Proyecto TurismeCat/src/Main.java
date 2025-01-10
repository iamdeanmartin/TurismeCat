public void main() {
}
//Metodo para la elección del rider
public static void EleccionRiders(String nombre) {
    //Inicio Variables
    String Confirmacion = "";
    int[] ridersAleatorios = new int[3]; //Se almacenan los riders seleccionados por el random.

    //Final Variables

    //Inicio Metodo
    Scanner scanner = new Scanner(System.in);
    int opcion = 0;

    String[] Nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula", "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; // En este apartado definimos estáticamete los riders que habrán disponibles.
    String[] Descripciones = { //En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.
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
    double[] Valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3, 4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //Este último apartado otorga una puntuación a cada rider.

    Random rand = new Random(); //Debemos imoportar el random ya que queremos que cada vez que se inicie el programa se muestren diferentes riders para que el programa sea más realista.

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

    System.out.println("A continuación  se le mostrarán diversas opciones. Indique con qué Rider desea completar su viaje...");
    System.out.print("Seleccione el número del rider que desea elegir (1-3): ");
    while (true) { //Este bucle es para la elección del rider.


        for (int j = 0; j < 3; j++) { //Con este bucle for se muestran los riders almacenados en el array con sus respectivas descripciones y valoraciones.
            int indice = ridersAleatorios[j];
            System.out.println((j + 1) + ". " + Nombres[indice] + " \n- " + Descripciones[indice] + " \n- Valoración: " + Valoraciones[indice]);
        }

        while (opcion < 1 || opcion > 3) { //Nos aseguramos que el usuario introduce un valor válido.
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 3) {
                System.out.println("Opción no válida. Intente de nuevo.");
            }
        }

        scanner.nextLine(); //Limpiamos el buffer para que el programa funcione.

        int indiceElegido = ridersAleatorios[opcion - 1];
        System.out.println("\nHa elegido a: " + Nombres[indiceElegido]);

        boolean confirmado = false;
        while (!confirmado) {
            System.out.println("¿Está seguro/A de su elección? (si/no): ");
            Confirmacion = scanner.nextLine();

            if (Confirmacion.equalsIgnoreCase("si")) { //Si escribe mayusculas o minusculas da igual el programa lo detecta igual.
                confirmado = true;  // Salimos del bucle de confirmación
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("Ha cancelado la elección. Elija nuevamente.");
                opcion = 0;  // Reiniciamos la opción para permitir una nueva elección
                break;  // Volver a mostrar las opciones
            } else { //En el caso de que no se ingrese si o no se vuelve a repetir la confirmación.
                System.out.println("Por favor, ingrese 'si' para confirmar o 'no' para cancelar.");
            }
        }

        if (confirmado) {
            break;
        }
    }
    //Final Metodo
}