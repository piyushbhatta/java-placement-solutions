package StreamInOne;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
public class sortTheList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4,1,6,2,5);
        List<Integer> ans = list.stream().sorted().toList();
        List<Integer> ans1 = list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(ans);
        System.out.println(ans1);
        System.out.println(list);
    }
}
