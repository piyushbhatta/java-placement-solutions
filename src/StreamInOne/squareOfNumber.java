package StreamInOne;

import java.util.Arrays;
import java.util.List;

public class squareOfNumber {
    public static void main(String[] args) {
        int[] arr = {2,4,5,7,8};
        int[] sqr=Arrays.stream(arr).map(a->a*a).toArray();
        System.out.println(Arrays.toString(sqr));
    }
}
