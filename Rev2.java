import java.util.*;
public class Rev2
{
public static void main(String[] args)
{
int arr[]=new int[5];
int len=arr.length;
int i;
Scanner sc=new Scanner(System.in);
for(i=0;i<=len-1;i++)
{
arr[i]=sc.nextInt();
}
int temp;
int start=0,end=len-1;
while(start<end)
{
temp=arr[start];
arr[start]=arr[end];
arr[end]=temp;
start++;
end--;
}
System.out.println(Arrays.toString(arr));
}
}
