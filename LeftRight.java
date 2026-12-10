

public class LeftRight {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int total = 0;
        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {

            int rightSum = total - leftSum - arr[i];

            System.out.println(
                "Index " + i +
                ": Left = " + leftSum +
                ", Right = " + rightSum
            );

            leftSum += arr[i];
        }
    }
}
