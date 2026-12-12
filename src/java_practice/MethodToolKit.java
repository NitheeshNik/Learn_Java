import java.util.Scanner;

public class MethodToolKit {
    // Part B

    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= MathDemo.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }

        }
        return true;
    }
    // Factorial

    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Get Grade
    static String getGrade(int marks) {
        if (marks < 0 || marks > 100) {
            return "Invalid";
        } else if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 40) {
            return "D";
        }
        return "Fail";

    }

    // Average
    static double average(int[] marks) {
        if (marks.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    // Part B
    // Overloading
    static int max(int a, int b) {
        return MathDemo.max(a, b);
    }

    static int max(int a, int b, int c) {
        return MathDemo.max(a, MathDemo.max(b, c));
    }

    // varargs
    static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        int[] scores = { 85, 90, 72, 38, 95 };

        System.out.println("===== A: METHODS =====");
        System.out.printf("Is %d prime?     : %b%n", n, isPrime(n));
        System.out.printf("%d! (factorial)  : %d%n", n, factorial(n));
        System.out.printf("Grade for %d    : %s%n", marks, getGrade(marks));
        System.out.printf("Average         : %.2f%n", average(scores));

        System.out.println("===== B: OVERLOADING AND VARARGS =====");
        System.out.printf("max(4, 9)       : %d%n", max(4, 9));
        System.out.printf("max(4, 9, 6)    : %d%n", max(4, 9, 6));
        System.out.printf("sum()           : %d%n", sum());
        System.out.printf("sum(1, 2, 3)    : %d%n", sum(1, 2, 3));
        System.out.printf("sum(10, 20, 30, 40) : %d%n", sum(10, 20, 30, 40));

        sc.close();
    }
}