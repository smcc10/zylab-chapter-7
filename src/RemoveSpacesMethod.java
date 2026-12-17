import java.util.Scanner;

public class RemoveSpacesMethod {

    public static String removeSpaces (String userString) {

        for (int i = 0; i < userString.length(); i++) {
            if (userString.charAt(i) == ' ') {
                userString = userString.substring(0, i) + userString.substring(i + 1);
                i--;
            }
        }
        return userString;
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        String userString = scnr.nextLine();

        System.out.println(removeSpaces(userString));
    }
}
