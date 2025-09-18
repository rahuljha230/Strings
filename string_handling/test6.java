package string_handling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// check and unchecked
public class test6
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); // read in string
        System.out.println("enter 1st no : ");
        String num1= br.readLine();
        System.out.println("enter 2nd no : ");
        String num2 = br.readLine();
        System.out.println(num1+num2);
        int x = Integer.parseInt(num1); // read in number
        int y= Integer.parseInt(num2);
        System.out.println(x+y);

    }
}
