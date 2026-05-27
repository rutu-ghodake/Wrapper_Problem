/*Q5. Write a Java program to remove duplicate characters from a string and print the result.
Input :- programming
Output :- progamin
Explanation / Logic:
Traverse string character by character
For each character, check whether it already appeared earlier
If not appeared → add to result string*/
import java.util.*;

public class Wrapper_class5
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String str = sc.nextLine();

        String result = "";

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            boolean found = false;

            for(int j = 0; j < result.length(); j++)
            {
                if(ch == result.charAt(j))
                {
                    found = true;
                    break;
                }
            }

            if(!found)
            {
                result = result + ch;
            }
        }

        System.out.println("After removing duplicates: " + result);
    }
}