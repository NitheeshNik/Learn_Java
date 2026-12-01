public class RecursionPractice {
    static void countdown(int n) {
        if (n == 0) {
            System.out.println("Go !");
            return;
        }
        System.out.println(n + " ");
        countdown(n - 1);

    }

    static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    static long factorial(int n) {

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(fib(6));
    }
}