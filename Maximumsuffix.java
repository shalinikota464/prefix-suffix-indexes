

public class Maximumsuffix{
    public static void main(String[] args) {

        int[] arr = {2, -1, 3, -4, 5};

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {

            sum = sum + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum Suffix Sum: " + maxSum);
    }
}
