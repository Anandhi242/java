public class SumMatrix
{
public static void main(String[] args) {
      // int arr[][] = new int[5][5];
      int arr[][] = {
        {1,2,3},
        {4,5,6,7},
        {8,9}
      };
      // 6 22 17
      
      // System.out.println(Arrays.deepToString(arr));
      // System.out.println(Arrays.toString(arr[2]));
      // System.out.println(arr[1][0]);
      // arr[1][1] = 10;
      // System.out.println(Arrays.deepToString(arr));
      // System.out.println(arr.length);
      // System.out.println(arr[1].length);
      
      // for(int i=0;i<arr.length;i++){
      //   for(int j=0;j<arr[i].length;j++){
      //     System.out.print(arr[i][j]+" ");
      //   }
      //   System.out.println();
      
      int sum = 0;
      for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[i].length;j++){
          sum += arr[i][j];
        }
        System.out.println(sum);
        sum=0;
      }
    }
}