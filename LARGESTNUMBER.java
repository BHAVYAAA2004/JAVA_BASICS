import java.util.*;

public class LARGESTNUMBER {
    public static void numbers(int arr[])
    {
        int s=Integer.MAX_VALUE;
        int l=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(l<arr[i])
            {   
                l=arr[i];
            }
            if(s>arr[i])
            {
                 s=arr[i];
            }
               
        }
        System.out.println("LARGEST NUMBER:"+l);
        System.out.println("SMALLEST NUMBER:"+s);
    }
    public static void main(String[] args) {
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
        numbers(arr);
        sc.close();
    }
}
