public static boolean HoraActualCatala() { //Metodo en catalan

    Scanner scanner = new Scanner(System.in);

    //Variable Numérica
    int hora = 0;
    double IncrementoNocturnitat = 2.63;

    //Variable Boleana
    boolean HoraCorrecta = false;
    boolean extraNoche = false;

    System.out.println("Si us plau, introdueix l'hora de la sol·licitud del servei...");

    do {
        hora = scanner.nextInt();
        if (hora > 23 || hora < 0) {
            System.out.println("¡¡L'hora introduïda és incorrecta!! Torna-ho a intentar...");
        }
        else if (hora >= 22 || hora < 6) {
            HoraCorrecta = true;
            extraNoche = true;
            System.out.println("S'hi afegiràn " + IncrementoNocturnitat + "$ degut al plus de nocturnitat...");
        }
        else {
            System.out.println("No s'aplicarà la tarifa nocturna...");
            HoraCorrecta = true;
        }
    } while (!HoraCorrecta);

    return extraNoche;
}