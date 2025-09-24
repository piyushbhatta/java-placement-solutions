package StreamInOne;

import java.util.Arrays;

public class sumOfListInteger {
    public static void main(String[] args) {
        int[] arr = {1,3,5,6,2,7,8,9};
        int n= Arrays.stream(arr).reduce((a,b)-> a+b).getAsInt();
        System.out.println(n);
    }
}
