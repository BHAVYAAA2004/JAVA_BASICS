import java.util.*;
public class BINARYSEARCH {
    public static int binarysearch(int arr[],int key)
    {
        int start=0,end=arr.length;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(arr[mid]==key)
            {
                return mid;
            }
            if(arr[mid]<key)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return -1;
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
        System.out.println("ENTER KEY:");
         int key=sc.nextInt();
        int index= binarysearch(arr,key);
        if(index==-1)
        System.out.println("NOT FOUND");
        else
        System.out.println("KEY FOUND AT:"+index);
        sc.close();
    }
}
