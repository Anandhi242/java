import java.util.Scanner;

public class Game {

    static int sumNatural(int n) {

        if (n == 1)
            return 1;

        return n + sumNatural(n - 1);
    }

    static int summation(int n, int m) {

        if (m == 1)
            return sumNatural(n);

        return summation(sumNatural(n), m - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        System.out.println(summation(n, m));
    }
}
