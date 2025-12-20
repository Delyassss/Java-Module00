public class Program
{
    public static void main(String[] args) {
        int digits =  479598;
        int res = 0;

        while (digits > 0) {
            int a = digits % 10;
            res += a;
            digits /= 10;
        }
        System.out.println(res);
    }
}