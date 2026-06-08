import java.util.*;

public class Freq {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> a = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++) {
            a.add(sc.nextLine());
        }

        HashMap<String,Integer> map = new HashMap<>();

        for(String s : a) {

            map.put(s, map.getOrDefault(s, 0) + 1);
        }


System.out.println(map);
    }
}