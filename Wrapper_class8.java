/*Q8.Write a Java program to find the longest word in a given sentence.
Explanation / Logic:
Split sentence into words
Compare length of each word
Track the word with maximum length*/
import java.util.*;

public class Wrapper_class8
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String str = sc.nextLine();
		
        String words[] = str.split(" ");

        String longest = "";
        for(int i = 0; i < words.length; i++)
        {
            if(words[i].length() > longest.length())
            {
                longest = words[i];
            }
        }

        System.out.println("Longest word is: " + longest);
    }
}
