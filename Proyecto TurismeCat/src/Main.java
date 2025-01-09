public static boolean HoraActualCatala() { /**Metodo en catalan*/

        Scanner scanner = new Scanner(System.in);

        /**Variable Numérica*/
        int hora;
        double incrementoNocturnitat = 2.63;

        /**Variable Boleana*/
        boolean horaCorrecta = false;
        boolean extraNoche = false;

        System.out.println("Si us plau, introdueix l'hora de la sol·licitud del servei...");

        do {
            hora = scanner.nextInt();
            if (hora > 23 || hora < 0) {
                System.out.println("¡¡L'hora introduïda és incorrecta!! Torna-ho a intentar...");
            } else if (hora >= 22 || hora < 6) {
                horaCorrecta = true;
                extraNoche = true;
                System.out.println("S'hi afegiràn " + incrementoNocturnitat + "$ degut al plus de nocturnitat...");
            } else {
                System.out.println("No s'aplicarà la tarifa nocturna...");
                horaCorrecta = true;
            }
        } while (!horaCorrecta);

        return extraNoche;

    }

    }