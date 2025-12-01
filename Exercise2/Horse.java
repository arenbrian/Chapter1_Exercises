package Exercise2;
import java.util.Random;

public class Horse extends Thread {
    private int id;
    private Random generator;

    public Horse(int id) {
        this.id = id;
        this.generator = new Random();
    }

    @Override
    public void run() {
        int position = 0;

        while (position < 100) {
            // strideDistance between 6 and 10 inclusive
            int strideDistance = generator.nextInt(5) + 6;
            position += strideDistance;

            // Print horse ID and current stride sum
            System.out.println("Horse #" + id + ": " + position);

            // (Optional) small pause so output is easier to follow
            // Not required by the assignment, you can remove this if you want
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                break;
            }
        }
        // When position >= 100, loop ends and thread stops
    }
}
