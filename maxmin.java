import java.util.Scanner;

public class maxmin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();   
        int b = sc.nextInt();   

        int max, min;

        
        if (a > b) {
            max = a;
        } else {
            max = b;
        }

        
        if (a < b) {
            min = a;
        } else {
            min = b;
        }

        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}
