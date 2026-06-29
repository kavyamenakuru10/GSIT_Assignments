package weekly_assignment;

public class CountDigits_Weekly_27June 
{
	public static void main(String[] args) 
	{
		int num = 987654;
		System.out.print("No. of Digits in " +num+ " = ");
		int i = 0;
		
		for(; num>0; num=num/10)
		{
			i++;
		}
		System.out.println(i);
	}
}
