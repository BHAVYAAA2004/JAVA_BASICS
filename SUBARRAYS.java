import java.util.Scanner;
public class SUBARRAYS {
    public static void subarrays(int arr[])
    {
        int ts=0,sum=0;
        for(int i=0;i<arr.length;i++)
        {
            int start=i;
            for(int j=i;j<arr.length;j++)
            {
                int end=j;
                for(int k=start;k<=end;k++)
                {
                 System.out.print(arr[k]+" ");
                 sum=sum+arr[k];
                 ts++;
                }            
                System.out.println();
                System.out.println("SUM:"+sum);
            }
           System.out.println();
        }
         System.out.println("TOTAL NUMBER OF SUBARRAYS:"+ts);
    }
    public static void main(String[] args) 
    {
               Scanner sc=new Scanner(System.in);
                int n;
                System.out.println("ENTER N:");
                n=sc.nextInt();
                int[] arr = new int[n];
                System.out.println("ENTER ELEMENTS:");
                for(int i=0;i<n;i++)
                {
                    arr[i]=sc.nextInt();
                }
                subarrays(arr);
                sc.close();
    }  
}

 