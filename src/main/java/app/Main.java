package app;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("1. Введіть ціле число: ");
        int a = Integer.parseInt(sc.nextLine());
        System.out.println("Квадрат числа " + a + " дорівнює " + pow(a) + ".");
        System.out.println();

        double r = 10.5;
        double h = 21.5;
        System.out.println("2. Об'єм циліндра з радіусом " + r + " і висотою " + h + " дорівнює " + volume(r, h) + ".");
        System.out.println();

        int[] array = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println("3. Масив чисел: " + Arrays.toString(array));
        System.out.println("Сума всіх елементів масиву дорівнює " + sumArray(array) + ".");
        System.out.println();

        System.out.print("4. Введіть рядок: ");
        String s = sc.nextLine();
        System.out.println("Рядок в зворотньому порядку: " + reverseStr(s));
        System.out.println();

        System.out.print("5. Введіть a: ");
        int a1 = Integer.parseInt(sc.nextLine());
        System.out.print("  Введіть b: ");
        int b1 = Integer.parseInt(sc.nextLine());
        System.out.println(" Результат " + a1 + "^" + b1 + " дорівнює " + pow(a1, b1) + ".");
        System.out.println();

        System.out.print("6. Введіть ціле число n: ");
        int n = Integer.parseInt(sc.nextLine());
        System.out.print("Введіть текстовий рядок: ");
        String text = sc.nextLine();
        printNtimes(text, n);

    }

    private static int pow(int a) {
        return a * a;
    }

    private static double volume(double r, double h) {
        return 3.14 * (r * r) * h;
    }

    private static int sumArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    private static String reverseStr(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    private static int pow(int a, int b) {
        int result = 1;
        if (b == 0) return result;
        else {
            for (int i = 1; i <= b; i++) {
                result *= a;
            }
            return result;
        }

    }

    private static void printNtimes(String str, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(str);
        }
    }
}
