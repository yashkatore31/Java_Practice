/*
Q13. Write a java program to calculate the compound intrest.
*/

import java.util.*;

class CompoundIntrest
{
	public static void main(String args[])
	{
		double principle = Double.parseDouble(args[0]);
		double IntrestRate = Double.parseDouble(args[1]);
		double NumofYears = Double.parseDouble(args[2]);
		
		double CIntrest = principle*(Math.pow(1+IntrestRate/100,NumofYears));
		
		System.out.printf("Compound Intrest is %f", CIntrest);
	}

}

/* output

C:\Java_September>javac CompoundIntrest.java

C:\Java_September>java CompoundIntrest 21000 3 5
Compound Intrest is 24344.755560


*/