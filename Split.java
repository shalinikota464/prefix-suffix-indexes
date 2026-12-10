

public class Split{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 0};

        int total = 0;
        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        boolean found = false;

        for (int i = 0; i < arr.length - 1; i++) {

            leftSum += arr[i];

            int rightSum = total - leftSum;

            if (leftSum == rightSum) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Can be split into equal sum parts");
        } else {
            System.out.println("Cannot be split into equal sum parts");
        }
    }
}
