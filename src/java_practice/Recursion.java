public class Recursion {
    // Recursion: a method that calls itself
    /*
     * Every recursive methods need two things
     * 1.Base case: when to stop.
     * 2.Recursive case: a smaller version of the same problem
     */

    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
    /*
     * factorial(5) = 5 * factorial(4)
     * = 5 * 4 * factorial(3)
     * = 5 * 4 * 3 * factorial(2)
     * = 5 * 4 * 3 * 2 * factorial(1)
     * = 5 * 4 * 3 * 2 * 1 = 120
     */
}