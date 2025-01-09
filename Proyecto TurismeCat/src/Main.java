//Metodo en catalan
public static void HoraActualCatala() {
    Scanner scanner = new Scanner(System.in);
    //Inici Variables
    int hora = 0;
    double IncrementoNocturnitat = 2.63; //Aquí es guarda l'extra per nocturnitat ja calculat.
    boolean HoraCorrecta = false; //Creem aquest booleà per a la condició del bucle do-while.
    //Final Variables

    //Inici Mètodes
    System.out.println("Si us plau, introdueixi l'hora de la sol·licitud del servei...");

    do {
        hora = scanner.nextInt();
        if (hora > 23 || hora < 0) { //El if fa de condicional per a un valor d'hora incorrecte.
            System.out.println("¡¡L'hora introduïda és incorrecta!! Torni-ho a intentar...");
        } else if (hora >= 22 || hora < 6) { // Aquí es mostra l'increment de nocturnitat.
            HoraCorrecta = true;
            System.out.println("A vostè se li afegiran " + IncrementoNocturnitat + " $\ndebido al plus de nocturnitat.");
        } else { // Condició en cas d'una hora no considerada com a nocturnitat.
            System.out.println("A vostè no se li aplicarà la tarifa nocturna.");
            HoraCorrecta = true;
        }
    } while (!HoraCorrecta);
    //Final Mètode
}