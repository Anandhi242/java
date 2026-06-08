import java.util.*;

public class StringRev {
    public static void main(String[] args) {
    
      String s = "abcba";
      int len = s.length();
      int start = 0, end = len-1;
      boolean isPal = true;
      while(start <  end){
        if(s.charAt(start) != s.charAt(end)){
          isPal = false;
          break;
        }
        start++;
        end--;
      }
      System.out.println(isPal);
    }
}