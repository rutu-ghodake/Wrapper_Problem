/*Q7.Check whether a given string is a palindrome, ignoring spaces and case.
Input :- A man a plan a canal Panama
Output :- Palindrome
Explanation / Logic:
Remove spaces from string
Convert string to lowercase
Reverse the cleaned string
Compare original and reversed*/
import java.util.*;

public class Wrapper_class7
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter sentence:");
        String str=sc.nextLine();

        str=str.replace(" ","").toLowerCase();

        int start=0;
        int end=str.length()-1;
        boolean flag=true;

        while(start<end)
        {
            if(str.charAt(start)!=str.charAt(end))
            {
                flag=false;
                break;
            }
            start++;
            end--;
        }

        if(flag)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}