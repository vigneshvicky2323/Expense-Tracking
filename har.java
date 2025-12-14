public class har {
    public static int sumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Harshad Numbers up to 50:");
        for (int i = 1; i <= 50; i++) {
            int sum = sumOfDigits(i);
            if (i % sum == 0) {
                System.out.print(i + " ");
            }
        }
    }
}