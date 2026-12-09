public class MethodToolKit {

    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            return false;

        }
        return true;
    }
    // Part B

    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // part 3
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

    public static void main(String[] args) {
        System.out.println(isPrime(2));
        System.out.println(factorial(7));
        System.out.println(getGrade(60));
    }

}