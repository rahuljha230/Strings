package string_handling;
// try can run without catch with finally but can't say the exception
public class test7
{
    public static void main(String[] args)
    {
        try
        {
            int a= 10;
            int b=0;
            int c=a/b;
            System.out.println(" c = "+c);

        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        finally    // --> resource block use
        {
            System.out.println("Main yaha bhi pahuch gya");
        }
        System.out.println("Thanks");


    }
}
