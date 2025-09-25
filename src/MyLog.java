import java.util.Scanner;

public class MyLog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x;
        int iteration;
        while (true) {
            System.out.print("Введіть х: ");
            x = sc.nextDouble();
            System.out.print("Введіть кількість членів для ряду: ");
            iteration = sc.nextInt();
            if (Math.abs(x) < 1 && iteration >= 0) {
                System.out.printf("My calculation log = %.8f", calculateMyLog(x, iteration));
                System.out.printf("\nMath.log = %.8f", Math.log((1 + x) / (1 - x)));
                break;
            }
        }
    }

    private static double calculateMyLog(double x, int iteration) {
        double result = 0.0;
        for (int i = 0; i < iteration; i++) {
            double factor = Math.pow(x, 2 * i + 1) / (2 * i + 1);
            result += factor;
        }
        return 2 * result;
    }

}
