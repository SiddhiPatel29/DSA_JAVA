import java.util.Scanner;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of heights: ");
        int n = sc.nextInt();
        
        int[] height = new int[n];
        System.out.print("Enter the heights of the container: ");
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        int maxArea = maxArea(n, height);
        System.out.println("The maximum area of water that can be contained is: " + maxArea);
    }
    public static int maxArea(int n, int height[]){
        int h = 0, w = 0;
        int left = 0, right = n - 1;
        int maxWater = 0;
        while(left < right){
            h = Math.min(height[left], height[right]);
            w = right - left;
            maxWater = Math.max(maxWater, h * w);
            if(height[left] < height[right]) left++;
            else right--;
        }
        return maxWater;
    }
}
