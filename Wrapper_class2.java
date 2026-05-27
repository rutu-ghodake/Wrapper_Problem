/*Q2.Given a sentence, reverse each word individually without changing the word positions.
Input :-  Java is very easy
Output :- avaJ si yrev ysae
Explanation / Logic:
Split the string into words using space
Reverse each word using loop
Join them back with space*/
import java.util.*;

public class Wrapper_class2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        String words[] = str.split(" ");
        String result = "";

        for(int i=0; i<words.length; i++)
        {
            char ch[] = words[i].toCharArray();

            int start = 0;
            int end = ch.length-1;

            while(start < end)
            {
                char temp = ch[start];
                ch[start] = ch[end];
                ch[end] = temp;

                start++;
                end--;
            }

            result = result + new String(ch) + " ";
        }

        System.out.println("Output: " + result.trim());
    }
}