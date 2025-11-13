import java.util.Scanner;

class BINOMIAL
{
    int fact(int n)
    {
        int f=1;
        for(int i=1;i<=n;i++)
        {
            f=f*i;
        }
        return f;
    }
    int bcoff(int n,int r)
    {
        return (fact(n)/(fact(r)*fact(n-r)));
    }
    public  void main(String[] args) {
        int n,r;
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER N:");
        n=sc.nextInt();
        System.out.println("ENTER R:");
        r=sc.nextInt();
        System.out.println(bcoff(n,r));
        sc.close();

    }
}