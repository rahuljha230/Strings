package string_handling;

public class str1
{
    String fun(String str)
    {  String g="";
     char first = str.charAt(0);
     char last = str.charAt(str.length()-1);
             g=g+last; //+str.substring(1,str.length()-1)+first;
     int i;
     for(i=1;i<str.length()-1;i++)
     {
         g=g + str.charAt(i);
     }
     
     g=g+first;
     return g;
    }
    public static void main(String[] args)
    {
        String str = "abc@123";  //12
        int i ,sum=0;
        for(i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(ch>=48 && ch<=57)
            {
                sum = sum +ch;
            }
        }
        System.out.println(sum);
    }
}
