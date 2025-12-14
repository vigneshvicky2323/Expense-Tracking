import java.util.*;

class Expense {
    int id;
    String date, category, note;
    double amount;

    Expense(int id, String date, String category, double amount, String note) {
        this.id = id;
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    public String toString() {
        return id + " | " + date + " | " + category + " | ₹" + amount + " | " + note;
    }
}

public class gg {
    static ArrayList<Expense> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int id = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Total 6.Exit");
            int ch = sc.nextInt(); sc.nextLine();
            if (ch == 6) break;

            switch (ch) {
                case 1 -> add();
                case 2 -> list.forEach(System.out::println);
                case 3 -> update();
                case 4 -> delete();
                case 5 -> total();
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void add() {
        //System.out.print("id: "); String d = sc.nextLine();
        System.out.print("Date: "); String d = sc.nextLine();
        System.out.print("Category: "); String c = sc.nextLine();
        System.out.print("Amount: "); double a = sc.nextDouble(); sc.nextLine();
        System.out.print("Note: "); String n = sc.nextLine();
        list.add(new Expense(id++, d, c, a, n));
        System.out.println("Expense Added!");
    }

    static Expense find(int i) {
        return list.stream().filter(e -> e.id == i).findFirst().orElse(null);
    }

    static void update() {
        System.out.print("Expense ID: "); int i = sc.nextInt(); sc.nextLine();
        Expense e = find(i);
        if (e != null) {
            System.out.print("New Amount: "); e.amount = sc.nextDouble(); sc.nextLine();
            System.out.print("New Note: "); e.note = sc.nextLine();
            System.out.println("Updated!");
        } else System.out.println("Not Found");
    }

    static void delete() {
        System.out.print("Expense ID: "); int i = sc.nextInt(); sc.nextLine();
        Expense e = find(i);
        if (e != null) {
            list.remove(e);
            System.out.println("Deleted!");
        } else System.out.println("Not Found");
    }

    static void total() {
        double sum = 0;
        for (Expense e : list) sum += e.amount;
        System.out.println("Total Expense = ₹" + sum);
    }
}
