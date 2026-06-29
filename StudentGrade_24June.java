package daily_assignment;

public class StudentGrade_24June 
{
	public static void main(String[] args) 
	{
		int marks = 74;
		
		if(marks>=90 && marks<=100)
			System.out.println("Grade A" );
		
		else if(marks>=75 & marks<90)
			System.out.println("Grade B" );
		
		else if(marks>=60 & marks<75)
			System.out.println("Grade C" );
		
		else if(marks>=40 & marks<60)
			System.out.println("Grade D" );
		
		else
			System.out.println("Fail");
	}

}
