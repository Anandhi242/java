import java.util.*;

public class Removevowels
{
    public static void main(String[] args)
    {
        String s1 = "hello all";

        String s3 = "";

        String vowels = "aeiou";

        for(int i=0; i<s1.length(); i++)
        {
            char c = s1.charAt(i);

            if(!vowels.contains(c + ""))
            {
                s3 += c;
            }
        }

        System.out.println(s3);
    }
}