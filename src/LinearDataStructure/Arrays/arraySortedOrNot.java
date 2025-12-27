package LinearDataStructure.Arrays;

public class arraySortedOrNot {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 8, 14, 15};
        System.out.println(check(arr));
        int[] arr1 = {9, 7, 5, 3, 1};
        System.out.println(checkDescending(arr1));
    }
    public static boolean check(int[] arr){
        for(int i=1;i< arr.length;i++){
            if(arr[i-1]>arr[i]){
                return false;
            }
        }
        return true;
    }
    public static boolean checkDescending(int[] arr){
        for(int i=1;i< arr.length;i++){
            if(arr[i-1]<arr[i]){
                return false;
            }
        }
        return true;
    }
}
