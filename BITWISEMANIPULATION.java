import java.util.*;
public class BITWISEMANIPULATION {
    public static void oddeven(int n)
    {
        int bitmask=1;
        if((n & bitmask)==0)
        {
            System.out.println("EVEN");
        }
        else
        {
            System.out.println("ODD");
        }
        
    }
    public static void getbit(int n,int i) 
    {
        int bitmask=1<<i;
        if(n*bitmask==0)
        {
            System.out.println("THE iTH BIT IS 0");
        }
        else
        {
            System.out.println("THE iTH BIT IS 1");
        }
    }
    public static int setbit(int n,int i) 
    {
        int bitmask=1<<i;
        return(n|bitmask);
        
    }
    public static int clearIthbit(int n,int i) 
    {
        int bitmask=~(1<<i);
        return(n & bitmask);
        
    }
    public static void main(String args[])
    {
       // System.out.println(5&6);
        //System.out.println(5|6);
        //oddeven(11);
        System.out.println(clearIthbit(10,1));
         
    }
}
