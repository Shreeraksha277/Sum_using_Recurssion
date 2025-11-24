import java.util.Scanner;
public class Resum 
{

    public static int PrintSum(int n)
    {
        if (n==1)
         {
            return 1;
         }
        else
        {
            return n +PrintSum(n-1);
        }
        
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers ");
        int n=sc.nextInt();
        System.out.println("The sum of the first " + n+ " natural number is  " +PrintSum( n));


    }
    
}
