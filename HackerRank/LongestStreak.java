import java.util.Scanner;

public class LongestStreak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int streak = 0;
        int maxstreak = 0;

        for (int i = 0; i < n; i++) {

            int questions = sc.nextInt();

            if (questions > 0) {

                streak++;

                if (streak > maxstreak) {
                    maxstreak = streak;
                }

            } else {

                streak = 0;
            }
        }

        System.out.println(maxstreak);
    }
}