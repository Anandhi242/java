import java.util.*;

public class FreDictionary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();
for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        char ans = ' ';
        int max = 0;

        for(char ch : map.keySet()) {
            if(map.get(ch) > max) {
                max = map.get(ch);
                ans = ch;
            }
        }

        System.out.println(ans);
    }
}