package StreamInOne;

import java.util.Arrays;
import java.util.List;

public class squareTheOddNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14);
        int[] ans = list.stream()
                        .filter(n->n%2==1)
                        .map(a->a*a)
                        .mapToInt(Integer::intValue)//Wrapper Class to int as list is Of <Integer>
                        .toArray();

        System.out.println(Arrays.toString(ans));
    }
}
