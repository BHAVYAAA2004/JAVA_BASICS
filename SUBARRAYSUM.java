import java.util.Scanner;
public class SUBARRAYSUM {
    
    public static void maxsubarrays(int arr[])
    {
        int sum;
        int ts=0,maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            int start=i;
            for(int j=i;j<arr.length;j++)
            {
                sum=0;
                int end=j;
                for(int k=start;k<=end;k++)
                {
                 System.out.print(+arr[k]+" ");
                 sum=sum+arr[k];
                 ts++;
                }          
                if(sum>=maxsum)
                {
                    maxsum=sum;
                }
                System.out.println();
            }
           System.out.println();
        }
        System.out.println("MAXSUM:"+maxsum);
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
                System.err.println();
                maxsubarrays(arr);
                sc.close();
    }  
}

 

