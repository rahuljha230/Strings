package string_handling;

import java.util.Scanner;

public class test5
{
    public static void main(String[] args)
    {
        try
        {
            Scanner sc = new Scanner(System.in);
            System.out.println(" enter 2 no : " );
                    int a= sc.nextInt();
                    int b= sc.nextInt();
                    int c=a/b;
                    if(c<=0)
                    {
                     throw new Exception("bhai c mai 0 ya usase kam agya");
                    }
            System.out.println(c);
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

    }
}
