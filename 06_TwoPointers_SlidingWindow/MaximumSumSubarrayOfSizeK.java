import java.util.Scanner;

public class MaximumSumSubarrayOfSizeK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the size of the subarray (k): ");
        int k = sc.nextInt();

        if(k <= 0 || k > n){
            System.out.println("Invalid input: k should be less than or equal to n.");
            return;
        }

        int result = maximumSumSubarrayOfSizeK(n, k, arr);
        System.out.print(result);
    }
    public static int maximumSumSubarrayOfSizeK(int n, int k, int arr[]){
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < k; i++){
            sum += arr[i];
        }
        maxSum = sum;

        for(int i = k; i < n; i++){
            sum = sum - arr[i-k] + arr[i];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}
