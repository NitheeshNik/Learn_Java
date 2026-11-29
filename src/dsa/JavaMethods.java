public class JavaMethods {

    // Four kinds of methods
    static void greet() {
        System.out.println("Hello, java!"); // no input, no output
    }

    static void greetUser(String name) { // input, no output
        System.out.println("Hello, " + name);
    }

    static int square(int n) { // input and output
        return n * n;
    }

    static int add(int a, int b) {
        return a + b;
    }

    static int cube(int n) {
        return n * n * n;
    }

    // end
    // Age Checking
    static String checkAge(int age) {
        if (age >= 18) {
            return "adult";
        }
        return "Minor";
    }

    // pass by value: methods get copies
    static void change(int x) {
        x = 50;
        System.out.println("inside: " + x);
    }

    public static void main(String[] args) {
        greet();
        greetUser("nitheesh");
        System.out.println(square(2));
        int total = add(5, 3);
        System.out.println(total);
        System.out.println(cube(3));
        System.out.println(checkAge(22));
        // pass by value
        int a = 10;
        change(a);
        System.out.println("outside: " + a);

    }

}