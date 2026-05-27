/*Q1.Write a Java program to count the number of vowels, consonants, digits, and special characters present in a given string.
Explanation / Logic:
Traverse the string character by character using a loop
Check:
If character is a vowel (a, e, i, o, u)
Else if it is an alphabet → consonan
Else if it is a digit (0–9)
Otherwise → special character
Maintain separate counters for each*/
import java.util.*;
public class Wrapper_class1
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str=sc.nextLine();
		
		int vowels=0;
		int consonants=0;
		int digits=0;
		int special=0;
		
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(Character.isLetter(ch))
			{
				ch=Character.toLowerCase(ch);
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
				{
					vowels++;
				}
				else
				{
					consonants++;
				}
			}
			else if(Character.isDigit(ch))
			{
				digits++;
			}
			else if(!Character.isWhitespace(ch))
			{
				special++;
			}
		}
		System.out.println("vowels:"+vowels);
		System.out.println("consonants:"+consonants);
		System.out.println("digits:"+digits);
		System.out.println("special characters:"+special);
	}
}
