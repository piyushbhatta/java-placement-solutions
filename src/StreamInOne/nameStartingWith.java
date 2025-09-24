package StreamInOne;

import java.util.Arrays;
import java.util.List;

public class nameStartingWith {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aman", "Piyush", "Parkhi", "Rohit", "Ankit");

        names.stream()
                .filter(n-> n.startsWith("A"))
                .forEach(n-> System.out.print(n+" "));

        names.stream()
                .filter(n-> n.startsWith("P"))
                .forEach(n-> System.out.print(n+" "));
    }
}
