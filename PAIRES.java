import java.util.Scanner;

public class PAIRES {
    public static void paires(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            int crr=arr[i];
            for(int j=i+1;j<arr.length;j++)
            {
                System.out.print("("+crr+","+arr[j]+")");
            }
            System.out.println();
        }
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
                paires(arr);
                sc.close();
    }  
}