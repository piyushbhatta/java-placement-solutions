package StreamInOne;
import java.util.Arrays;
import java.util.List;
public class countNumberGreaterThen50 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(31, 41, 53, 64, 72, 52, 46, 78);
        int count = (int)list.stream().filter(n->n>50).count();
        System.out.println(count);
    }
}
