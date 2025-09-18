package string_handling;

public class test3
{
    public static void main(String[] args)
    {
      try
      {
          int a=10;
          int b=0;
          int c =a/b;
          System.out.println("c = "+c);
      }
      catch(ArithmeticException e)
      {
          System.out.println(e);
      }
      try
      {
          int arr[]={11,22,33,44};
          System.out.println(arr[4]);
      }
      catch(ArrayIndexOutOfBoundsException e)
      {
          System.out.println(e);
      }

    }
}
