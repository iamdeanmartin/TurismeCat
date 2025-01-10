public void main() {
}

//Metodo en ingles
public static void RiderChoice(String name) {
    //Inicio Variables
    String Confirmacion = "";
    int[] ridersAleatorios = new int[3]; //The randomly selected riders are stored here.

    //Final Variables

    //Inicio Metodo
    Scanner scanner = new Scanner(System.in);
    int opcion = 0;

    String[] Nombres = {"Juan", "Ramón", "Mohammed", "Rai", "Lucía", "Paula", "Pau", "Biel", "Alejandro", "Alexandra", "Gerard", "Pol", "Luís", "Jordi", "Francesc"}; // In this part we define the available riders statically.
    String[] Descripciones = { //In this part we define their characteristics so the user has more decision power in choosing their rider.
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
    double[] Valoraciones = {4.5, 3.8, 4.0, 5.0, 4.9, 3.5, 4.3, 4.7, 3.9, 5.0, 4.2, 4.4, 4.6, 3.7, 4.8}; //The last part assigns a rating to each rider.

    Random rand = new Random(); //We need to import random because we want different riders to appear each time the program runs to make it more realistic.

    for (int i = 0; i < 3; i++) {
        int indice;
        boolean unico = false; //The loop ensures that a rider is not repeated.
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

    System.out.println("The following options will be shown. Please select which rider you would like to complete your trip...");
    System.out.print("Select the number of the rider you wish to choose (1-3): ");
    while (true) { //This loop is for the rider selection.


        for (int j = 0; j < 3; j++) { //With this for loop, we show the riders stored in the array with their respective descriptions and ratings.
            int indice = ridersAleatorios[j];
            System.out.println("\n"+(j + 1) + ". " + Nombres[indice] + " \n- " + Descripciones[indice] + " \n- Rating: " + Valoraciones[indice]);
        }

        while (opcion < 1 || opcion > 3) { //We make sure the user enters a valid value.
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 3) {
                System.out.println("Invalid option. Please try again.");
                scanner.nextLine();
            }
        }

        scanner.nextLine(); //Clear the buffer to make the program work.

        int indiceElegido = ridersAleatorios[opcion - 1];
        System.out.println("\nYou have chosen: " + Nombres[indiceElegido]);

        boolean confirmado = false;
        while (!confirmado) {
            System.out.println("Are you sure about your choice? (yes/no): ");
            Confirmacion = scanner.nextLine();

            if (Confirmacion.equalsIgnoreCase("yes")) { //It doesn't matter if it's uppercase or lowercase, the program detects it the same.
                confirmado = true;  // Exit the confirmation loop
            } else if (Confirmacion.equalsIgnoreCase("no")) {
                System.out.println("You have canceled the choice. Please choose again.");
                opcion = 0;  // Reset the option to allow a new choice
                break;  // Show options again
            } else { //If the user doesn't input "yes" or "no", the confirmation repeats.
                System.out.println("Please enter 'yes' to confirm or 'no' to cancel.");
            }
        }

        if (confirmado) {
            break;
        }
    }
    //Final Metodo
}