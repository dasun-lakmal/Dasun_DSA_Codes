import java.util.Scanner;

public class RabbitProblem {

    private static final int[] CACHE = new int[1000];
    private static int cachedUpTo = 2;

    public static int rabbits(int month) {
        if (month == 1 || month == 2) {
            return 1;
        }
        if (month <= cachedUpTo) {
            return CACHE[month];
        }
        for (int m = cachedUpTo + 1; m <= month; m++) {
            CACHE[m] = CACHE[m - 1] + CACHE[m - 2];
        }
        cachedUpTo = Math.max(cachedUpTo, month);
        return CACHE[month];
    }

    static {
        CACHE[1] = 1;
        CACHE[2] = 1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of months: ");
        int months = input.nextInt();

        if (months < 1) {
            System.out.println("Invalid month");
        } else {
            System.out.println("Rabbit pairs: " + rabbits(months));
        }

        input.close();
    }
}