import java.util.Scanner;

public class Main {

    // Задача 1: Проверка треугольника
    public static void triangle(int a, int b, int c) {
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Это треугольник");
        } else {
            System.out.println("Это не треугольник");
        }
    }

    // Задача 2: Расстояние между точками
    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Задача 3: Возведение в степень (итеративное)
    public static double power(double a, int n) {
        double result = 1;
        int absN = Math.abs(n);
        
        for (int i = 0; i < absN; i++) {
            result *= a;
        }
        
        return n >= 0 ? result : 1 / result;
    }

    // Задача 4: Рекурсивное возведение в степень
    public static double powerRecursive(double a, int n) {
        // Базовый случай: любое число в степени 0 равно 1
        if (n == 0) {
            return 1;
        }
        // Рекурсивный случай: a^n = a * a^(n-1)
        return a * powerRecursive(a, n - 1);
    }

    // Задача 5: Рекурсивное вычисление чисел Трибоначчи
    public static int tribonacci(int n) {
        // Базовые случаи:
        if (n == 0 || n == 1) {
            return 0; // T0 = 0, T1 = 0
        }
        if (n == 2) {
            return 1; // T2 = 1
        }
        
        // Рекурсивный случай: Tn = T(n-1) + T(n-2) + T(n-3)
        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Тестирование задачи 1
        System.out.println("=== Задача 1: Проверка треугольника ===");
        triangle(1, 1, 2);
        triangle(7, 6, 10);
        triangle(8, 13, 17);
        
        // Тестирование задачи 2
        System.out.println("\n=== Задача 2: Расстояние между точками ===");
        System.out.println("Введите x1, y1, x2, y2:");
        double x1 = scanner.nextDouble();
        double y1 = scanner.nextDouble();
        double x2 = scanner.nextDouble();
        double y2 = scanner.nextDouble();
        System.out.println("Расстояние: " + distance(x1, y1, x2, y2));
        
        // Тестирование задачи 3
        System.out.println("\n=== Задача 3: Возведение в степень (итеративное) ===");
        System.out.println("Введите число a и степень n:");
        double a = scanner.nextDouble();
        int n = scanner.nextInt();
        System.out.println(a + "^" + n + " = " + power(a, n));
        
        // Тестирование задачи 4
        System.out.println("\n=== Задача 4: Рекурсивное возведение в степень ===");
        System.out.println("2^5 = " + powerRecursive(2, 5));    // 32
        System.out.println("3^3 = " + powerRecursive(3, 3));    // 27
        System.out.println("5^0 = " + powerRecursive(5, 0));    // 1
        
        // Тестирование задачи 5
        System.out.println("\n=== Задача 5: Числа Трибоначчи ===");
        System.out.println("T0 = " + tribonacci(0));   // 0
        System.out.println("T1 = " + tribonacci(1));   // 0
        System.out.println("T2 = " + tribonacci(2));   // 1
        System.out.println("T3 = " + tribonacci(3));   // 1 (0+0+1)
        System.out.println("T4 = " + tribonacci(4));   // 2 (0+1+1)
        System.out.println("T5 = " + tribonacci(5));   // 4 (1+1+2)
        System.out.println("T6 = " + tribonacci(6));   // 7 (1+2+4)
        
        scanner.close();
    }

    @Override
    public String toString() {
        return "Main []";
    }
}