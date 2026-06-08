import java.util.*;

public class Parking{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of parking zones
        int[] zones = new int[n];

        for (int i = 0; i < n; i++) {
            zones[i] = sc.nextInt();
        }

        int capacity = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (zones[i] > capacity) {
                count++;
            }
        }

        System.out.println(count);
    }
}