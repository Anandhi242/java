public class Rec2
{
static int n=1;
public static int display()
{
if(n==5)
	return n;
else{
	n++;
	display();
System.out.println(n);
return n;
}}
public static void main(String[] args)
{
display();
}
}



