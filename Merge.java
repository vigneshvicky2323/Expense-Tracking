import java.util.ArrayList;

public class Merge{
    public static void main(String[]args){


        ArrayList<Integer> list1  = new ArrayList<>();

        list1.add(40);
        list1.add(30);
        list1.add(20);

        ArrayList<Integer> list2  = new ArrayList<>();

        list2.add(70);
        list2.add(80);

        list1.addAll(list2);

        System.out.println(list1);
    }
}