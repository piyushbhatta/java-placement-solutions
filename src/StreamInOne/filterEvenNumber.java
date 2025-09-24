package StreamInOne;

import java.util.Arrays;
import java.util.List;

public class filterEvenNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35, 40);

        list.stream()
                .filter(n -> n%2==0)
                .forEach(n-> System.out.print(n+" "));

        List<Integer> evenNumber = list.stream().filter(n->n%2==0).toList();
        System.out.println(evenNumber);
        System.out.println(list);
    }
}
