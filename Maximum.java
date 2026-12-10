
public class Maximum {
    public static void main(String[] args) {

        int[] arr = {2, -1, 3, -4, 5};

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum Prefix Sum: " + maxSum);
    }
}
