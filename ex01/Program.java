import java.util.Scanner;
public class Program
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        int nub = sc.nextInt();
        int track = 0;
        int numberofiteraction = 0;
        if (nub == 1 ||  nub <= 0)
        {
            System.out.println("IllegalArgument");
            return ;
        }
        for (int i = 1; i <= nub; i++)
        {
            if (nub % i == 0)
            {
                numberofiteraction++;
                track++;
            }
            if (track > 2)
            {
                numberofiteraction++;
                System.out.println("false " + numberofiteraction);
                return ;
            }
            numberofiteraction++;
        }
        if (track == 2)
        {
            numberofiteraction++;
            System.out.println("Prime Number " +  numberofiteraction);
        }
    }
}