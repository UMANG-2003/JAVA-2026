// Find Second Smallest and Second Largest Element in an array
import java.util.Arrays;

class Solution{
    public static void secLargest(int[] arr,int n){
        if (n == 0 || n == 1) {
            System.out.println(-1 + " " + -1);  
            return;
        }

        Arrays.sort(arr);
        System.out.println("Second Smallest - "+ arr[1]);
        System.out.println("Second Largest - "+ arr[n-2]);
    }
}

public class Q2{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,8};
        int n=arr.length;
        Solution.secLargest(arr, n);
    }
}