// // Find the Largest element in an array
// brute forc

import java.util.Arrays;

 class Solution{
    public static int sortArr(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
 }

 public class Q1{ 
    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5,9};
        System.out.println(Solution.sortArr(arr1));
    }
 }


// optimal

// class Solution{
//     public static int sortArr(int[] arr,int n){
//         int max=arr[0];
//         for(int i=0;i<n;i++){
//             if(max<arr[i]){
//                 max=arr[i];
//             }
//         }

//         return max;
//     }
// }

// public class Q1{
//     public static void main(String[] args) {
//         int arr1[]={1,2,3,4,5,9};
//         int n=arr1.length;
//         System.out.println(Solution.sortArr(arr1,n));
//     }
//  }




