package Arrays;

public class ReversingAnArray {
    public static void main(String[] args) {
        int[] arr = { 800, 404, 3, 6, 999 };
        System.out.println("Before reverse");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
        System.out.println("After reverse");
        for (int i = 0; i < arr.length; i++) {
            reverse(arr, 0, arr.length - 1);
            System.out.println(arr[i]);
        }

    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;

        }
    }
}