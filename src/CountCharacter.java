import java.util.Scanner;

public class CountCharacter {

    public static int countCharacters(char userChar, String userString) {
        int count = 0;
        for (int i = 0; i < userString.length(); i++) {
            if (userString.charAt(i) == userChar) {
                count++;
            }
        }return count;

    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        char userChar = scnr.next().charAt(0);
        String userString = scnr.nextLine();

        System.out.println(countCharacters(userChar, userString));
    }
}
