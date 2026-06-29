package weekly_assignment;

public class FibonacciSeries_Weekly_27June 
{
	public static void main(String[] args) 
	{
		int first = 0;
		int second = 1;
		int count = 8;
		System.out.print(first+ " " +second+ " ");
		
		for(int i=0; i<count; i++)
		{
			int next = first+second;
			System.out.print(next+ " ");
			first = second;
			second = next;
		}
	}
}
