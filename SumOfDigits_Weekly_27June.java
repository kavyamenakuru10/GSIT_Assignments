package weekly_assignment;

public class SumOfDigits_Weekly_27June 
{
	public static void main(String[] args) 
	{
		int num = 4567;
		System.out.print("Sum of Digits in " +num+ " = ");
		int sum = 0;
		
		for (int i=0; num>0; i++)
		{
			sum = sum + num%10;
			num = num/10;
		}
		System.out.println(sum);
	}
}
