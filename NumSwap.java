/*
Q14. Write a java program swap two number using third variable.
*/

class NumSwap
{
	public static void main(String args[])
	{
		int Num1 = Integer.parseInt(args[0]);
		int Num2 = Integer.parseInt(args[1]);
		
		int Num3 = Num1;
		Num1 = Num2;
		Num2 = Num3;
		
		System.out.printf("Swaped Number is %d and %d",Num1, Num2);
	}

}

/* output


C:\Java_September>javac NumSwap.java

C:\Java_September>java NumSwap 10 20
Swaped Number is 20 and 10

*/