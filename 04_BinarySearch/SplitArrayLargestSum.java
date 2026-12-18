import java.util.Scanner;

public class SplitArrayLargestSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the no. of sub-arrays: ");
        int subArrays = sc.nextInt();

        int result = paintersPartition(arr, subArrays);
        System.out.print(result);
    }
    public static int calcSubArrays(int arr[], int sum){
        int totalSubArrays = 1;
        long elements = 0;
        for (int i = 0; i < arr.length; i++) {
            if(elements + arr[i] <= sum){
                elements += arr[i];
            }else{
                totalSubArrays++;
                elements = arr[i];
            }
        }
        return totalSubArrays;
    }
    public static int paintersPartition(int arr[], int subArrays){
        int sum = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            max = Math.max(max, arr[i]);
        }
        int low = max, high = sum;
        while(low <= high){
            int mid = low + (high - low)/2;
            int totalSubArrays = calcSubArrays(arr, mid);
            if(totalSubArrays > subArrays){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return low;
    }
}

