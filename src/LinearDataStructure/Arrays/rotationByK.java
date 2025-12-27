package LinearDataStructure.Arrays;

import java.util.Arrays;

public class rotationByK {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        rotation(arr,4);
        System.out.println(Arrays.toString(arr));
    }
    public static void rotation(int[] arr, int k){
        int n= arr.length-1;
        reverse(arr,0,n-k);
        reverse(arr,n-k+1,n);
        reverse(arr,0, n);
    }
    public static void reverse(int[] arr, int start, int end){
        while(start<end){
            swap(arr, start, end);
            start++;
            end--;
        }
    }
    public static void swap(int[] arr, int start, int end){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
}
