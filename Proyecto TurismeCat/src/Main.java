public void main() {
}

public static void RiderChoice() { /**Metodo en ingles*/

        Random Aleatorio = new Random();/**Aleatorizamos el programa para que parezca mas realista*/

        //Variable String
        String confirmacion;
        String[] nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula",
                "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; /**In this part we define the available riders statically.*/
        String[] descripciones = { /**In this part we define their characteristics so the user has more decision power in choosing their rider.*/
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

        /**Variable Numérica*/
        int[] ridersAleatorios = new int[3];
        int opcion = 0;
        double[] valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3,
                4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; /*The last part assigns a rating to each rider./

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

        System.out.println("The following options will be shown. Please select which rider you would like to complete your trip...");

        System.out.print("Select the number of the rider you wish to choose (1-3): ");

        while (true) {
            for (int j = 0; j < 3; j++) {
                int indice = ridersAleatorios[j];
                System.out.println("\n" + (j + 1) + ". " + nombres[indice] + " \n- " + descripciones[indice] + " \n- Rating: " + valoraciones[indice]);
            }

            while (opcion < 1 || opcion > 3) { /*Control de errores para la elección del rider/
                opcion = scanner.nextInt();
                if (opcion < 1 || opcion > 3) {
                    System.out.println("Invalid option. Please try again.");
                    scanner.nextLine();
                }
            }

            scanner.nextLine(); /**Limpiamos el buffer para que el programa funcione.*/

            int indiceElegido = ridersAleatorios[opcion - 1];

            System.out.println("\nYou have chosen: " + nombres[indiceElegido]);

            while (!confirmado) {
                System.out.println("Are you sure about your choice? (yes/no): ");
                confirmacion = scanner.nextLine();

                if (confirmacion.equalsIgnoreCase("yes")) {
                    confirmado = true;
                } else if (confirmacion.equalsIgnoreCase("no")) {
                    System.out.println("You have canceled the choice. Please choose again.");
                    opcion = 0;   /**Reiniciamos la opción para permitir una nueva elección*/
                    break;
                } else {
                    System.out.println("Please enter 'yes' to confirm or 'no' to cancel.");
                }
            }
            if (confirmado) {
                break;
            }
    }
}