import java.util.Scanner;

public class AllocateBooks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the no. of students: ");
        int students = sc.nextInt();

        int result = allocateBooks(arr, students);
        System.out.print(result);
    }
    public static int calcStudents(int arr[], int pages){
        int students = 1;
        long pagesStudent = 0;
        for (int i = 0; i < arr.length; i++) {
            if(pagesStudent + arr[i] <= pages){
                pagesStudent += arr[i];
            }else{
                students++;
                pagesStudent = arr[i];
            }
        }
        return students;
    }
    public static int allocateBooks(int arr[], int students){
        int sum = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            max = Math.max(max, arr[i]);
        }
        int low = max, high = sum;
        while(low <= high){
            int mid = low + (high - low)/2;
            int stud = calcStudents(arr, mid);
            if(stud > students){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return low;
    }
    
}
