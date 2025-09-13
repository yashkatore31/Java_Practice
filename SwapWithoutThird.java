/*
Q15. Write a java program swap two number without using third variable.
*/

class SwapWithoutThird
{
	public static void main(String args[])
	{
		int Num1 = Integer.parseInt(args[0]);
		int Num2 = Integer.parseInt(args[1]);
		
		Num1 = Num1+Num2 ; // 20+30=50
		Num2 = Num1-Num2 ;// 50-30 = 20
		Num1 = Num1-Num2 ;//50-20 = 30
		
		System.out.printf("Swaped Number is %d and %d",Num1, Num2);
	}

}

/* 
C:\Java_September>javac SwapWithoutThird.java

C:\Java_September>java SwapWithoutThird 20 30

Swaped Number is 30 and 20

*/