import java.util.Scanner;

public class EvenOddInArray {

    public static boolean isArrayEven(int[] arrayValues) {
        int count = 0;
        for (int i = 0; i < arrayValues.length; i++) {
            if (arrayValues[i] % 2 == 0) {
                count++;
            }
        }
        if (count == arrayValues.length) {
            return true;
        }
        else  {
            return false;
        }
    }

    public static boolean isArrayOdd(int[] arrayValues) {
        int count = 0;
        for (int i = 0; i < arrayValues.length; i++) {
            if (arrayValues[i] % 2 != 0) {
                count++;
            }
        }
        if (count == arrayValues.length) {
            return true;
        }
        else  {
            return false;
        }
    }




    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int elements_count = input.nextInt();
        int[] arrayValues = new int[elements_count];

        for  (int i = 0; i < elements_count; i++) {
            arrayValues[i] = input.nextInt();
        }

        boolean arrayEven = isArrayEven(arrayValues);
        boolean arrayOdd = isArrayOdd(arrayValues);

        if  (!arrayEven && !arrayOdd) {
            System.out.println("not even or odd");
        }
        else if (arrayEven && !arrayOdd) {
            System.out.println("all even");
        }
        else if (arrayOdd && !arrayEven) {
            System.out.println("all odd");
        }

    }
}
