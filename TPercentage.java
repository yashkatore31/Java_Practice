/* Q11. Write a java program to enter marks of five subjects and calculate total marks and percentage. */

class TPercentage
{
	public static void main(String args[])
	{
		int sub1 = Integer.parseInt(args[0]);
		int sub2 = Integer.parseInt(args[1]);
		int sub3 = Integer.parseInt(args[2]);
		int sub4 = Integer.parseInt(args[3]);
		int sub5 = Integer.parseInt(args[4]);
		
		int tMarks = sub1+sub2+sub3+sub4+sub5;
		float percentage = tMarks/5;
		
		System.out.printf("Total marks is %d and percentage is %f",tMarks,percentage);
	}
	
}

/* Output: 

C:\Java_September>javac TPercentage.java

C:\Java_September>java TPercentage 90 80 86 68 70
Total marks is 394 and percentage is 78.000000

*/