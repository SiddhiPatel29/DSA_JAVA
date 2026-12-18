import java.util.Scanner;

public class FindtheSquareRootofanInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        int result = findSquareRoot(n);
        System.out.println(result);
    }
    public static int findSquareRoot(int n){
        long low = 0, high = n;
        while(low <= high){
            long mid = (low + (high - low)/2);
            if(mid * mid <= n){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return (int)high;
    }
}
