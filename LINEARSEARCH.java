import java.util.*;

public class LINEARSEARCH {
    public static int linearsearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("ENTER NUMBERS:");
        n=sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ENTER ELEMENTS:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
         System.out.println("ENTER KEY:");
         int key=sc.nextInt();
        int index=linearsearch(arr,key);
        if(index==-1)
        System.out.println("NOT FOUND");
        else
        System.out.println("KEY FOUND AT:"+index);
        sc.close();
    }
}
