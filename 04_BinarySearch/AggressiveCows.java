import java.util.Arrays;
import java.util.Scanner;

public class AggressiveCows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the number of cows to place: ");
        int totalCows = sc.nextInt();

        int result = aggressiveCows(arr, totalCows);
        System.out.print(result);
    }
    public static boolean placeCows(int arr[], int distance, int totalCows){
        int cntCows = 1, last = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] - last >= distance){
                cntCows++;
                last = arr[i];
            }
            if(cntCows >= totalCows) return true;
        }
        return false;
    }
    public static int aggressiveCows(int arr[], int totalCows){
        Arrays.sort(arr);
        int low = 1, high = arr[arr.length-1] - arr[0];
        while(low <= high){
            int mid = low + (high-low)/2;
            if(placeCows(arr, mid, totalCows) == true){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high;
    }
}
