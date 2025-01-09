public static boolean ActualTime() { /**Metodo en ingles*/
        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int hour;
        double nightTimeIncrease = 2.63;

        /**Variable Boleana*/
        boolean correctHour = false;
        boolean extraNoche = false;

        System.out.println("Please enter the time of the service request...");

        do {
            hour = scanner.nextInt();
            if (hour > 23 || hour < 0) { /**La condición verifica si el valor de la hora es incorrecto.*/
                System.out.println("!!The entered hour is incorrect!! Please try again...");
            } else if (hour >= 22 || hour < 6) { /**Esto muestra el incremento por nocturnidad.*/
                correctHour = true;
                extraNoche = true;
                System.out.println("An additional " + nightTimeIncrease + "$ will be added due to the night time surcharge...");
            } else { /** Condición para una hora que no se considera como hora nocturna.*/
                System.out.println("No night time surcharge will apply...");
                correctHour = true;
            }
        } while (!correctHour);

        return extraNoche;

    }