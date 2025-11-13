import java.util.Scanner;

public class STOCKS {
    public static int stocks(int prices[]){
        int buy=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<prices.length;i++)
        {
            if(buy<prices[i])
            {
                int profit=prices[i]-buy;
                maxprofit=Math.max(maxprofit,profit);
            }
            else
            {
                buy=prices[i];
            }
        }
        return maxprofit;
    }
     public static void main(String[] args) 
    {
               Scanner sc=new Scanner(System.in);
                int n;
                System.out.println("ENTER NUMBER OF SHARES:");
                n=sc.nextInt();
                int[] arr = new int[n];
                System.out.println("ENTER PRICES:");
                for(int i=0;i<n;i++)
                {
                    arr[i]=sc.nextInt();
                }
                System.out.println(stocks(arr));
                sc.close();
    }  
}
