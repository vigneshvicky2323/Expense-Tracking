import java.util.ArrayList;
import java.util.Collections;

public class ReverseCollections {
    public static void main(String[]args){


        ArrayList<Integer>list = new ArrayList<>();

        list.add(10);
        list.add(30);
        list.add(70);
        list.add(60);

        Collections.reverse(list);

        System.out.println(list);

    }
}