import java.util.Scanner;

public class Main {
    public static void
    main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите x (|x| < 1/3): ");
        double x = scanner.nextDouble();

        System.out.print("Введите n(количество членов): ");
        int n = scanner.nextInt();

        System.out.print("Введите e(граница): ");
        double e = scanner.nextDouble();

        if (Math.abs(x) >= 1.0/3) {
            System.out.println("Ошибка |x| должен быть меньше 1/3");
            return;
        }

        double a = 1;
        double sumN = 0;
        double sumE = 0;
        double sumE10 = 0;

        for (int i = 0; i < n; i++) {
            sumN += a;

            if (Math.abs(a) > e) {
                sumE += a;
            }
            if (Math.abs(a) > e/10) {
                sumE10 += a;
            }

            a = a*(-3*x);
        }

        double analyticSum = 1.0/(1+3*x);

        System.out.println("\nРезультаты: ");
        System.out.printf("1) Сумма %d слагаемых: %.10f%n", n, sumN);
        System.out.printf("2) Сумма слагаемых > %.10f: %.10f%n", e, sumE);
        System.out.printf("3) Сумма слагаемых > %.10f: %.10f%n", e/10, sumE10);
        System.out.printf("4) Аналитическое значение (бесконечный ряд): %.10f%n", analyticSum);
    }
}