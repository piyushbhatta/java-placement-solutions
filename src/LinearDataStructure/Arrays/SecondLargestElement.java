package LinearDataStructure.Arrays;
import java.util.*;

public class SecondLargestElement {
    public static void main(String[] args){
        int[] arr = {1,9,2,6,4};
        System.out.println(secondLargestOptimalSolution(arr));
    }
    public static int secondLargest(int[] arr){
        int max1 = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max1) max1=arr[i];
        }
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max2 && arr[i]!=max1){
                max2=arr[i];
            }
        }
        return max2;
    }
    public static int secondLargestOptimalSolution(int[] arr){
        int max= Integer.MIN_VALUE;
        int second_max= Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++){
            if(arr[i]>max){
                second_max=max;
                max=arr[i];
            } else if (arr[i]>second_max && arr[i]!=max) {
                second_max=arr[i];
            }
        }
        return second_max;
    }
}
