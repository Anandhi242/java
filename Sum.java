import java.util.*;
public class Sum
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int s=0;
int d=0;

while(n>0)
{
d=n%10;
s=s+d;
n=n/10;
}
System.out.println(s);
}
}