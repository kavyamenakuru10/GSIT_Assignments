package weekly_assignment;

public class FactorsOfNum_Weekly_27June 
{

	public static void main(String[] args) 
	{
		int num = 24;
		System.out.println("Factors of " +num+ "are:");
		
		for(int i=1; i<=num; i++)
		{
			if(num%i==0)
				System.out.println(i);
		}

	}

}
