package string_handling;

public class test4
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
        catch(Exception e) // excep ki maa -> excep class
        {
            System.out.println(e);
        }

    }
}
