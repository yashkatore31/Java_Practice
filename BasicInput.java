/*Q2. Write a java program to input all basic data types and print its output.*/

import java.util.*;

class BasicInput
{
	public static void main(String x[])
	{
		System.out.printf("Integer : %d%n",Integer.parseInt(x[0]));
		System.out.printf("Float : %f%n",Float.parseFloat(x[1]));
		System.out.printf("Char : %s%n",(x[2]));
		System.out.printf("String : %s%n",(x[3]));
		System.out.printf("Double : %.2f%n",Double.parseDouble(x[4]));
	}
}
