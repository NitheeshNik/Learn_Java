public class Test {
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

    static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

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

    public static void main(String[] args) {
        System.out.println(getGrade(82));
        System.out.println(isLeapYear(1900));
        System.out.println(average(new int[] { 85, 90, 72, 38, 95 }));
    }
}