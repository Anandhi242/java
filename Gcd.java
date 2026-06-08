import java.util.*;
public class Gcd //12,18
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int a,b;
int gcd1=0;
a=sc.nextInt();
b=sc.nextInt();

for(int i=1;i<=a && i<=b;i++)
{
if(a%i==0 && b%i==0)
{ gcd1=i;
}

}
System.out.println(gcd1);
}
}
