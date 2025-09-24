package StreamInOne;

import java.util.Arrays;
import java.util.List;

public class convertIntoUpperCase {
    public static void main(String[] args) {
        List<String> name = Arrays.asList("piYush", "Parkhi", "i Love You" );
        List<String> name1 =name.stream().map(String::toUpperCase).toList();
        System.out.println(name1);
        name1.stream().filter(n->n.startsWith("P")).forEach(n-> System.out.print(n+" "));
    }
}
