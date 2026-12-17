import java.util.Scanner;
import java.util.Random;

public class FlipACoin {

    public String headsOrTails(Random rand) {
        int flip =  rand.nextInt(2);

        if(flip == 1){
            return "tails";
        }
        else {
            return "heads";
        }
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random rand = new Random(2); // Unique seed
        int coinFlips = scnr.nextInt();

        for (int i = 0; i < coinFlips; i++){
            FlipACoin coin = new FlipACoin();
            System.out.println(coin.headsOrTails(rand));
        }
    }
}
