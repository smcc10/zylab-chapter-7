import java.util.Scanner;

public class StepCounter {

    public double stepsToMiles(int userSteps) {
        return userSteps / 2000.0;
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int userSteps = scnr.nextInt();
        double calcSteps = new StepCounter().stepsToMiles(userSteps);
        System.out.printf("%.2f", calcSteps);
    }
}
