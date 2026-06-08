import java.util.Scanner;
public class Rev
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int d=0;
int rem=0;
while(n>0)
{
d=n%10; 
rem=rem*10+d;
n/=10; 
}

System.out.println(rem);
}
}


