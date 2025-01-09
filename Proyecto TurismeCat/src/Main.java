/**METODO. 3*/
    public static boolean HoraActual() { /**Metodo en español*/
        /**Es necesario que sea boolean ya que necesitamos devolver la variable en el código más adelante.*/

        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int hora;
        double incrementoNocturnidad = 2.63; /*Se almacena el extra por nocturnidad/

        /**Variable Boleana*/
        boolean horaCorrecta = false; /**Conifirmación hora correcta*/
        boolean extraNoche = false;

        System.out.println("Por favor, introduce la hora de la petición del servicio...");

        do {
            hora = scanner.nextInt();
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
        } while (!horaCorrecta);

        return extraNoche;
    }