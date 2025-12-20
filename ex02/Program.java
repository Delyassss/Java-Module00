import java.util.Scanner;

public class Program
{
    static int sumofdigit(int digits)
    {
        int res = 0;
        while (digits > 0)
        {
            int a = digits % 10;
            res += a;
            digits /= 10;
        }
        return res;
    }

    static boolean isprime(int nub)
    {
        int track = 0;
        if (nub == 1 ||  nub <= 0)
        {
            return false;
        }
        for (int i = 1; i <= nub; i++)
        {
            if (nub % i == 0)
            {
                track++;
            }
            if (track > 2)
            {
                return false;
            }
        }
        if (track == 2)
        {
            return true;
        }
        return false;
    }

    public static void main(String[] args)
    {
        int count = 0;
        Scanner sc =new Scanner(System.in);
       while (true)
       {
           if (!sc.hasNextInt())
           {
               sc.next();
               break;
           }
           int input = sc.nextInt();
           if (input == 1 || input == 0) {
               continue;
           }
           if (input == 42)
           {
               System.out.printf("Count of coffee-request : " + count + "\n");
               break;
           }
           if (isprime(sumofdigit(input)) == true) {
               count++;
           }
       }
       return;
    }
}

