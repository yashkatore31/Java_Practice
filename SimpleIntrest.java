/* Q12. Write a java program to calculate the simple intrest. */

class SimpleIntrest
{
	public static void main(String args[])
	{
		int principle = Integer.parseInt(args[0]);
		int IntrestRate = Integer.parseInt(args[1]);
		int NumofYears = Integer.parseInt(args[2]);
		
		int simpleIntrest = (principle*IntrestRate*NumofYears)/100 ;
		
		System.out.printf("Calculated Simple Intrest is %d and final amount is %d", simpleIntrest , (principle+simpleIntrest));
	}

}

/* Output

C:\Java_September>javac SimpleIntrest.java

C:\Java_September>java SimpleIntrest 100 1 10
Calculated Simple Intrest is 10 and final amount is 110

*/