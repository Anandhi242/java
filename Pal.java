import java.util.Scanner;
public class Pal
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int o=n;
int d=0;
int rev1=0;
while(n>0)
{
d=n%10; 
rev1=rev1*10+d;
n/=10; 
}
if(o==rev1)
{
System.out.println("true");
}
else
	System.out.println("false");
}
}


