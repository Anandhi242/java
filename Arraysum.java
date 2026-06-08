import java.util.Scanner;

public class ArraySum {

    static int sum(int[] arr, int index) {

       
        if (index == arr.length) {
            return 0;
        }

  
        return arr[index] + sum(arr, index + 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = sum(arr, 0);

        System.out.println("Sum = " + result);

        sc.close();
    }
}