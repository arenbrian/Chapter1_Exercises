import java.util.Arrays;

public class GameDriver {
    public static void main(String[] args) {
    
        int numPlayers = Integer.parseInt(args[0]);

        
        String[] message = Arrays.copyOfRange(args, 1, args.length);

        // Create the players
        Player[] players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(i + 1);
        }

        // Pass the message from player 1 to player n,
        // each one randomly swapping two words
        for (int i = 0; i < numPlayers; i++) {
            message = players[i].hearAndWhisper(message);
        }

        players[numPlayers - 1].sayMessage(message);
    }
}
