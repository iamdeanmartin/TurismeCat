//Metodo para la hora
//Metodo en español
public static void HoraActual() {

    Scanner scanner = new Scanner(System.in);
    //Inicio Variables
    int hora = 0;
    double IncrementoNocturnidad = 2.63; //Aquí se almacena el extra por nocturnidad ya calculado.
    boolean HoraCorrecta = false; //Creamos este boleano para la condición del bucle do-while.
    //Final Variables

    //Inicio Metodos
    System.out.println("Por favor, introduzca la hora de la petición del servicio...");

    do {
        hora = scanner.nextInt();
        if (hora > 23 || hora < 0) { //El if hace de condicional para valor de hora incorrecto.
            System.out.println("¡¡La hora introducida es incorrecta!! Vuelva a intentarlo...");
        } else if (hora >= 22 || hora < 6) { // Aquío se muestra el incremento de nocturnidad.
            HoraCorrecta = true;
            System.out.println("A usted se le agregarán " + IncrementoNocturnidad + " $\ndebido al plus de nocturnidad.");
        } else { // Condición en caso de una hora no considerada como nocturnidad.
            System.out.println("A usted no se le aplicará la tarifa nocturna.");
            HoraCorrecta = true;
        }
    } while (!HoraCorrecta);
    //Final Metodo
}