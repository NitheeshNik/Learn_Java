public class MethodToolKit {
    // Part B

    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            return false;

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
        if (marks < 1 || marks > 100) {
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
    static int max(int a, int b) {
        return Math.max(a, b);
    }

    static int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        System.out.println(isPrime(2));
        System.out.println(factorial(7));
        System.out.println(getGrade(60));
        System.out.println(average(new int[] { 66, 3, 44, 21, 45, 88 }));
        System.out.println(max(6, 7));
        System.out.println(max(5, 7, 9));
    }

}