public class RaceDriver {

    public static void main(String[] args) {
        int numHorses = 2;  // default value

        // Try to read the number of horses from the command line
        if (args.length > 0) {
            try {
                int input = Integer.parseInt(args[0]);
                // Validate range 2–5
                if (input >= 2 && input <= 5) {
                    numHorses = input;
                }
                // If out of range, keep default (2)
            } catch (NumberFormatException e) {
                // If invalid, keep default (2)
            }
        }

        // Create and start a thread for each horse
        Horse[] horses = new Horse[numHorses];

        for (int i = 0; i < numHorses; i++) {
            horses[i] = new Horse(i + 1); // horse IDs: 1, 2, ...
        }

        for (int i = 0; i < numHorses; i++) {
            horses[i].start();
        }

        // Wait for all horses to finish
        for (int i = 0; i < numHorses; i++) {
            try {
                horses[i].join();
            } catch (InterruptedException e) {
                // If interrupted, just continue
            }
        }
    }
}

