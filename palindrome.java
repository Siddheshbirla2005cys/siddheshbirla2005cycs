import java.util.Scanner;

class Palindrome
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n, original, reverse = 0, digit;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        original = n;

        while(n > 0)
        {
            digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        if(original == reverse)
        {
            System.out.println("Palindrome Number");
        }
        else
        {
            System.out.println("Not a Palindrome Number");
        }

        sc.close();
    }
}