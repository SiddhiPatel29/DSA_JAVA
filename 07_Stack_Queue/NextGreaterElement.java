import java.util.Scanner;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result[] = nextGreaterElement(n, arr);
        System.out.print("Next Greater Elements are: ");
        for(int i=0; i<n; i++){
            System.out.print(result[i] + " ");
        }
    }
    public static int[] nextGreaterElement(int n, int arr[]){
        int result[] = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--){
            while(!st.empty() && st.peek() <= arr[i]) st.pop();

            if(st.empty()) result[i] = -1;
            else result[i] = st.peek();

            st.push(arr[i]);
        }
        return result;
    }
}
