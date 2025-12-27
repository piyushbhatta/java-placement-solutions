package LinearDataStructure.Arrays;
import java.util.Arrays;
import java.util.*;
public class LargestElementInArray {
    public static void main(String[] args){
        int[] arr ={1, 3, 4, 5 , 2, 10};
        System.out.println(Arrays.toString(arr));
        System.out.println(findMax(arr));
    }
    public static int findMax(int[] arr){
        int max=Integer.MIN_VALUE;
        for(int i =0; i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
}
