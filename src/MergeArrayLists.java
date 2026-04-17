
import java.util.ArrayList;

public class MergeArrayLists {
    public static void main(String[] args) {

        ArrayList<Integer> ls1 = new ArrayList<>();
        ArrayList<Integer> ls2 = new ArrayList<>();


        for (int i = 1; i <= 10; i++) {
            ls1.add(i);
        }


        for (int i = 11; i <= 20; i++) {
            ls2.add(i);
        }

        ls1.addAll(ls2);

        System.out.println("Contents of ls1 after merging:");
        for (int num : ls1) {
            System.out.print(num + " ");

        }
    }

}
