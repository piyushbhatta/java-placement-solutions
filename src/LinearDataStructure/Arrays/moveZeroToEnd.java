package LinearDataStructure.Arrays;

import java.util.Arrays;

public class moveZeroToEnd {
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};
        moveZero(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void moveZero(int[] arr){
        int end=arr.length-1;
        int left=0;
        for(int i=0;i< arr.length;i++){
            if(arr[left]==0){
                if(arr[end]!=0){
                    rotateBy1(arr,left,end);
                    end--;
                }else{
                    end--;
                }
            }else{
                left++;
            }
        }
    }
    public static void rotateBy1(int[] arr, int start, int end){
        int firstElement = arr[start];
        for(int i=start+1;i<=end;i++){
            arr[i-1]=arr[i];
        }
        arr[end]=firstElement;
    }
}
