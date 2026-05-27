/*Q4.Check whether two given strings are anagrams of each other.
Example:
 listen and silent → Anagram
Explanation / Logic:
First check length of both strings
Count frequency of characters in both strings
Compare frequency of each character
If all match → anagram*/
import java.util.*;

public class Wrapper_class4
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String str1 = sc.nextLine();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine();

        if(str1.length() != str2.length())
        {
            System.out.println("Not Anagram");
            return;
        }

        char arr1[] = str1.toCharArray();
        char arr2[] = str2.toCharArray();

        boolean anagram = true;

        for(int i = 0; i < arr1.length; i++)
        {
            int count1 = 0;
            int count2 = 0;

            for(int j = 0; j < arr1.length; j++)
            {
                if(arr1[i] == arr1[j])
				{
                    count1++;
				}

                if(arr1[i] == arr2[j])
				{
                    count2++;
				}
            }

            if(count1 != count2)
            {
                anagram = false;
                break;
            }
        }

        if(anagram)
            System.out.println("Anagram");
        else
            System.out.println("Not Anagram");
    }
}