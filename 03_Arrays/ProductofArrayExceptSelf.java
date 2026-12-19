import java.util.Scanner;
import java.util.Arrays;

public class ProductofArrayExceptSelf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result[] = productExceptSelf(n, arr);
        System.out.println("Product of array except self:");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
    public static int[] productExceptSelf(int n, int arr[]){
        int result[] = new int[n];
        Arrays.fill(result, 1);
        
        for(int i = 1; i < n; i++){
            result[i] = result[i-1] * arr[i-1];
        }

        int suffix = 1;
        for(int i = n-2; i >= 0; i--){
            suffix *= arr[i+1];
            result[i] *= suffix;
        }
        return result;
    }
}
