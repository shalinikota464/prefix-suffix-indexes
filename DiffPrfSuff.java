
public class DiffPrfSuff {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int total = 0;
        int leftSum = 0;

        int minDifference = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {

            int rightSum = total - leftSum - arr[i];

            int difference = Math.abs(leftSum - rightSum);

            if (difference < minDifference) {
                minDifference = difference;
                index = i;
            }

            leftSum += arr[i];
        }

        System.out.println("Index: " + index);
        System.out.println("Minimum Difference: " + minDifference);
    }
}
