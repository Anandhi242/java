import java.util.*;
public class Largest
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int max=0; 
int d;
while(n>0)
{
d=n%10; 
if(d>=max) 
{
max=d; 
}
n=n/10;
 }
System.out.println(max);
}
}
