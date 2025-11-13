import java.util.Scanner;

public class TRAPPEDWATER {
   public static int trappedwater(int height[])
   {
     int n=height.length;
     int leftMax[]=new int[n];
     leftMax[0]=height[0];
     for(int i=1;i<n;i++)
     {
        leftMax[i]=Math.max(height[i],leftMax[i-1]);
     }
     int rightMax[]=new int[n];
     rightMax[0]=height[n-1];
     for(int i=n-2;i>=0;i--)
     {
        rightMax[i]=Math.max(height[i],rightMax[i+1]);
     }
     int trappedwater=0;
     for(int i=0;i<n;i++)
     {
        int waterlevel=Math.min(leftMax[i],rightMax[i]);
        trappedwater += Math.max(0, waterlevel - height[i]);
     }
     return trappedwater;
   }
    public static void main(String[] args) 
    {
               Scanner sc=new Scanner(System.in);
                int n;
                System.out.println("ENTER NUMBER OF ROWS:");
                n=sc.nextInt();
                int[] arr = new int[n];
                System.out.println("ENTER HEIGHT:");
                for(int i=0;i<n;i++)
                {
                    arr[i]=sc.nextInt();
                }
                System.out.println("TRAPPED RAIN WATER ="+trappedwater(arr));
                sc.close();
    }  
}
