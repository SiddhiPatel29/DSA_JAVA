import java.util.Scanner;

public class MinSubarrayLenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the minimum target sum: ");
        int target = sc.nextInt();

        int result = minSubarrayLenSum(n, target, arr);
        System.out.print(result);
    }
    public static int minSubarrayLenSum(int n, int target, int arr[]){
        int sum = 0, left = 0;
        int count = 0;
        int minCount = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){
            sum += arr[i];
            count++;
            while(sum >= target){
                minCount = Math.min(minCount, count);
                sum -= arr[left];
                count--;
                left++;
            }
        }
        return minCount == Integer.MAX_VALUE ? 0 : minCount;
    }
}
