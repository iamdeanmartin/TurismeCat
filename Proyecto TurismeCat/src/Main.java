//Metodo en ingles
public static void ActualTime() {
    Scanner scanner = new Scanner(System.in);
    // Start Variables
    int hour = 0;
    double NightTimeIncrease = 2.63; // This stores the calculated extra for night time.
    boolean CorrectHour = false; // We create this boolean for the do-while loop condition.
    // End Variables

    // Start Methods
    System.out.println("Please enter the time of the service request...");

    do {
        hour = scanner.nextInt();
        if (hour > 23 || hour < 0) { // The if condition checks for incorrect hour value.
            System.out.println("!!The entered hour is incorrect!! Please try again...");
        } else if (hour >= 22 || hour < 6) { // This shows the night time increase.
            CorrectHour = true;
            System.out.println("An additional " + NightTimeIncrease + " $\nwill be added due to the night time surcharge.");
        } else { // Condition for a time not considered as night time.
            System.out.println("No night time surcharge will apply.");
            CorrectHour = true;
        }
    } while (!CorrectHour);
    // End Method
}