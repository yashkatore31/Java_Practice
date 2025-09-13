/*
Q10. Write a java program to calculate area of an equilateral triangle.
*/

import java.util.*;
class AreaofEquiTriangle
{
	public static void main(String x[])
	{
		double side = Double.parseDouble(x[0]);
		double area = Math.sqrt(3)/4*(side*side); //formula- sqrt(3)/4*side^2
		
		System.out.printf(" Area of equilateral triangle is %f",area);
	}
}

/* Output:

C:\Java_September>javac AreaofEquiTriangle.java

C:\Java_September>java AreaofEquiTriangle 300
 Area of equilateral triangle is 38971.143170
 
 */