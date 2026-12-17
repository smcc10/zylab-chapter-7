import java.util.Scanner;

public class MaximumMagnitude {

    public static int maxMagnitude(int userVal1, int userVal2) {
        if  (Math.abs(userVal1) > Math.abs(userVal2)) {
            return userVal1;
        }
        else {
            return userVal2;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int userVal1 = input.nextInt();
        int userVal2 = input.nextInt();
        int result = maxMagnitude(userVal1, userVal2);
        System.out.println(result);
    }
}
