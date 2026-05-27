/*Q6.Find the first character in a string that does not repeat.
Input :- aabbcdeff
Output :-  c
Explanation / Logic:
For each character, count its frequency using loop
The first character with count = 1 is the answer*/
import java.util.*;
public class Wrapper_class6
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String str=sc.nextLine();
		char arr[]=str.toCharArray();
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
			if(count==1)
			{
				System.out.println("first non repecting string:"+arr[i]);
				break;
			}
		}
	}
}