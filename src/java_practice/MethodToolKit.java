public class MethodToolKit {

    // Part A
    static long factorial(int n) {
        if (n == 0) {
            System.out.println("Not an prime number");
            return 0;
        }
        return n * factorial(n - 1);
    }

    static String getGrade(int mark) {
        if (mark < 0 || mark > 100) {
            return "Invalid";
        }

        else if (mark >= 90) {
            return "A";
        }

        else if (mark >= 75) {
            return "B";
        } else if (mark >= 60) {
            return "C";
        }

        else if (mark >= 40) {
            return "D";
        }
        return "Fail";
    }

    public static void main(String[] args) {
        System.out.println(factorial(10));
        System.out.println(getGrade(90));

    }
}