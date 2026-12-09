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

    public static void main(String[] args) {
        System.out.println(isPrime(2));
    }

}