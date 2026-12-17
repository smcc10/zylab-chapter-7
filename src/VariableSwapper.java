import java.util.Scanner;

public class VariableSwapper {

    public void swapValues(int[] values) {
        int swapper =  values[0];
        values[0] = values[1];
        values[1] = swapper;
        System.out.println(values[0] + " " + values[1]);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] values = new int[2];

        values[0] = input.nextInt();

        values[1] = input.nextInt();

        new  VariableSwapper().swapValues(values);

    }
}
