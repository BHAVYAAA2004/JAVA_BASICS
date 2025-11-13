import java.util.Scanner;
public class ARRAYELEMENTS 
{
    public static boolean elements(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                if( i!=j &&arr[i]==arr[j])
                {
                    return true;
                }
               
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("ENTER N:");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ENTER ELEMENTS:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(elements(arr));
        sc.close();
    }
}

