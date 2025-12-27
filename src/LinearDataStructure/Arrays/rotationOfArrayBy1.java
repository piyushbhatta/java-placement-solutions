package LinearDataStructure.Arrays;

import java.util.Arrays;

public class rotationOfArrayBy1 {
    public static void main(String[] args) {
        int[] arr = {1,4,7,3,8};
        leftRotationBy1(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void rotateBy1(int[] arr){
        int firstElement = arr[0];
        for(int i=1;i< arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=firstElement;
    }
    public static void leftRotationBy1(int[] arr){
        int lastElement = arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            arr[i+1]=arr[i];
        }
        arr[0]=lastElement;
    }
}
