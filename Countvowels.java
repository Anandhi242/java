class Countvowels {
    public static void main(String[] args) 
    {
String s ="Keerthana";
char ch;
int c=0;
String s1=s.toLowerCase();
for(int i=0;i<=s1.length()-1;i++)
{
    
    ch=s1.charAt(i);
    if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
        c++;
}
System.out.println(c);

    }
}