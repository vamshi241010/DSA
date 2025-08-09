public class SecondMax {
    public static void main(String[] args) {
        int[] arr = {10, 45, 20, 99, 99, 88, 12};

        // Initialize first and second max
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secondMax = max; // update second before max changes
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("No second maximum found.");
        } else {
            System.out.println("Second Maximum: " + secondMax);
        }
    }
}
