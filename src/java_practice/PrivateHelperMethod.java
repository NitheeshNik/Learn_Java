class Validator {

    // PUBLIC: other classes are allowed to call this (the menu)
    public static String check(int marks) {
        if (!isValidMark(marks)) {
            return "Invalid";
        }
        return "OK";
    }

    // PRIVATE: only code inside Validator can call this (the kitchen)
    private static boolean isValidMark(int marks) {
        return marks >= 0 && marks <= 100;
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println(Validator.check(80));
        System.out.println(Validator.check(150));

        // System.out.println(Validator.isValidMark(80)); // this is private method you
        // can't call into main
    }
}