
import java.util.*;

public class Leading0
{
    public static void main(String[] args)
    {
        String s1="0000123";

        int i;

        for(i=0; i< s1.length(); i++)
        {
            if(s1.charAt(i)!='0')
            {
                break;
            }
        }

        System.out.println(s1.substring(i));
    }
}