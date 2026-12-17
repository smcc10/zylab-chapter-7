import java.util.Scanner;

public class ValuesBelow {
    static Scanner scanner = new Scanner(System.in);

    public static void getUserValues(int[] myArr) {
        for  (int i = 0; i < myArr.length; i++) {
            myArr[i] = scanner.nextInt();
        }
    }
    public static void outputIntsLessThanOrEqualToThreshold(int[] userValues, int upperThreshold) {
        for (int i = 0; i < userValues.length; i++) {
            if (userValues[i] < upperThreshold) {
                System.out.print(userValues[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        int numVals = scanner.nextInt();
        int[] userValues = new int[numVals];
        int upperThreshold;

        getUserValues(userValues);

        upperThreshold = scanner.nextInt();
        outputIntsLessThanOrEqualToThreshold(userValues, upperThreshold);
        System.out.println();
    }
}