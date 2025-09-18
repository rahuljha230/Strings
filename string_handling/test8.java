package string_handling;

import java.util.Scanner;

public class test8
{
    public static void main(String[] args)
    {
        try(Scanner sc = new Scanner(System.in))  // try without catch and finally(try with resource)
        {
            System.out.println("enter 2 no : ");
            int a= sc.nextInt();
            int b= sc.nextInt();
            int c=a/b;
            System.out.println(c);
        }

    }
}


