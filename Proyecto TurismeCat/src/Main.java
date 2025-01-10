public void main() {
}
//METODO. 5
public static void EleccionRiders() { /**Metodo en español*/

        Random Aleatorio = new Random(); /**Aleatorizamos el programa para que parezca mas realista*/

        /**Variable String*/
        String confirmacion;
        String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula", "Pau", "Biel",
                "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; /**En este apartado definimos estáticamete los riders que habrán disponibles.*/
        String[] descripciones = { /**En este otro apartado definimos sus características para que el usuario pueda tener más poder de decisión en la elección de su rider.*/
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

        /**Variable Numérica*/
        int[] ridersAleatorios = new int[3]; /**Se almacenan los riders seleccionados por el random.*/
        int opcion = 0;
        double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3,
                4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; /**Este último apartado otorga una puntuación a cada rider.*/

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


        System.out.println("A continuación se te mostrarán diversas opciones. Indica con qué Rider deseas completar tu viaje...");

        System.out.print("Selecciona el número del rider que quieres elegir (1-3): ");

        while (true) { /**Se elije un rider*/

            for (int j = 0; j < 3; j++) {
                int indice = ridersAleatorios[j];
                System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Valoración: " + valoraciones[indice]);
            }

            while (opcion < 1 || opcion > 3) { /**Control de errores para la elección del rider*/
                opcion = scanner.nextInt();
                if (opcion < 1 || opcion > 3) {
                    System.out.println("Opción no válida. Intenta de nuevo...");
                }
            }

            scanner.nextLine(); /**Limpiamos el buffer para que el programa funcione.*/

            int indiceElegido = ridersAleatorios[opcion - 1];

            System.out.println("\nHas elegido a: " + nombres[indiceElegido]);

            while (!confirmado) {
                System.out.println("¿Estás seguro/A de su elección? (si/no): ");
                confirmacion = scanner.nextLine();
                if (confirmacion.equalsIgnoreCase("si")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("Has cancelado la elección. Elige nuevamente...");
                    opcion = 0;  /**Reiniciamos la opción para permitir una nueva elección*/
                    break;
                } else {
                    System.out.println("Por favor, ingresa 'si' para confirmar o 'no' para cancelar.");
                }
            }
            if (confirmado) {
                break;
            }
    }
}