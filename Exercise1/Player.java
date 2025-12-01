
import java.util.Random;

public class Player {
    private int id;
    private Random random;

    public Player(int id) {
        this.id = id;
        this.random = new Random();
    }

    // Player receives the message, randomly swaps two words,
    // then passes it along (returns the modified array)
    public String[] hearAndWhisper(String[] message) {
        if (message.length >= 2) {
            int index1 = random.nextInt(message.length);
            int index2 = random.nextInt(message.length);

            // Ensure two different positions
            while (index2 == index1) {
                index2 = random.nextInt(message.length);
            }

            // Swap the two words
            String temp = message[index1];
            message[index1] = message[index2];
            message[index2] = temp;
        }
        return message;
    }

    public void sayMessage(String[] message) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < message.length; i++) {
            sb.append(message[i]);
            if (i < message.length - 1) {
                sb.append(" ");
            }
        }
        System.out.println(sb.toString());
    }
}
