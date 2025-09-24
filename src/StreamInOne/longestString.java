package StreamInOne;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class longestString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Piyush", "Parkhi Monga", "My Baby");
        String longest = list.stream()
                                .max(Comparator.comparingInt(String::length))
                                .orElse("No Word Found");
        System.out.println(longest);
    }
}
