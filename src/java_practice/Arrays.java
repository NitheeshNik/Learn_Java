public class Arrays {
    public static void main(String[] args) {
        int[] marks = { 85, 90, 72, 60, 95 };
        int sum = 0;
        int max = marks[0];

        for (int mark : marks) {
            sum += mark;
            if (mark > max) {
                max = mark;
            }
        }
        System.out.println("Sum = " + sum);
        System.out.printf("Average = %.2f%n", (double) sum / marks.length);
        System.out.println("Max = " + max);

    }
}