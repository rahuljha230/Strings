package string_handling;
// multiple catches
import java.util.Scanner;

public class test2
{
    public static void main(String[] args)
    {
     try
     {   int arr[]={11,22,33,44};
         System.out.println(arr[4]);
         int a=10;
         int b=0;
         int c =a/b;
         System.out.println("c = "+c);
         //int arr[]={11,22,33,44};  will rise error so move it up
        // System.out.println(arr[4]);

     }
     catch(ArithmeticException e)
     {
         System.out.println(e);
     }
      catch(ArrayIndexOutOfBoundsException a)
      {
          System.out.println(a);
      }
    }
}
