import java.util.*;
class MultiDArray{
    public static void main(String[] args) {
int arr[][]={
    {1,2,3},
    {2,3,4},
    {4,5,6}
    };

System.out.println(Arrays.deepToString(arr));
System.out.println(arr[1][2]);
arr[2][1]=10;
System.out.println(Arrays.deepToString(arr));

System.out.println(arr.length);
for(int i=0;i<3;i++)
{
    for(int j=0;j<3;j++)
    {
        System.out.println(arr[i][j]);
    }
}
    }
}