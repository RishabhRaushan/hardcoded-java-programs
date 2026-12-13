//Program to check whether a number is palindrome or not
import java.util.*;
class PalindromeNumber
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check:");
        int n=sc.nextInt();
        sc.close();
        int r=0,m=0,temp=n;
        while(n>0)
        {
            r=n%10;
            m=(m*10)+r;
            n=n/10;
        }
        if(temp==m)
        {
            System.out.println(temp+" is a palindrome number.");
        }
        else
        {
            System.out.println(temp+" is not a palindrome number.");
        }
    }
}