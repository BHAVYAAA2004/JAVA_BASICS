import java.util.Arrays;
import java.util.Scanner;
public class INBUILTSORT {
    public static void sort(int arr[])
    {
        //Arrays.sort(arr);
        //Arrays.sort(arr,0,4);
        Arrays.sort(arr);
    }
     public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[])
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
        display(arr);
        sort(arr);
        System.out.println("SORTED ARRAY:");
        display(arr);
        sc.close();
    }
}
