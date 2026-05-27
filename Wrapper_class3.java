/*Q3.Write a Java program to find the most frequently occurring character in a string.
Explanation / Logic:
Convert string to character array
Use nested loops to count occurrences of each character
Track maximum count and corresponding character
Ignore already counted characters*/
import java.util.*;
public class Wrapper_class3
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the sentance:");
		String str=sc.nextLine();
		char arr[]=str.toCharArray();
		int max=0;
		char maxchar=' ';
		for(int i=0;i<arr.length;i++)
		{
			int count=0;
			for(int j=0;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					count++;
				}
			}
			if(count>max)
			{
				max=count;
				maxchar=arr[i];
			}
		}
		System.out.println("most frequently character:"+maxchar);
	}
}
