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