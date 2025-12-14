import java.util.ArrayList;

public class Evennum {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        
    
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        list.add(30);

        
        list.removeIf(n -> n % 2 == 0);

        
        System.out.println("After removing even numbers: " + list);
    }
}
