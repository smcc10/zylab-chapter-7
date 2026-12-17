import java.util.Arrays;
import java.util.Scanner;

public class SortAnArray {

    public static void sortArray(int[] myArr) {
        for (int i = 0; i < myArr.length - 1; i++) {
            for (int j = 0; j < myArr.length - 1 - i; j++) {
                if (myArr[j] > myArr[j + 1]) {
                    int temp = myArr[j];
                    myArr[j] = myArr[j + 1];
                    myArr[j + 1] = temp;
                }
            }
        }


    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int elements_count = scnr.nextInt();
        int[] myArr = new int[elements_count];

        for (int i = 0; i < elements_count; i++) {
            myArr[i] = scnr.nextInt();
        }

        sortArray(myArr);

        for (int i = 0; i < myArr.length; i++) {
            System.out.print(myArr[i] + " ");
        }
    }
}
