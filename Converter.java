/*Q6. Write a java program to enter length in centimeter and convert into meter and kilometer.*/

class Converter
{
	public static void main(String args[])
	{
		int length = Integer.parseInt(args[0]);
		float meter = length/100;
		float kilometer = length/10000;
		System.out.printf("Length in meter is %f%n",meter);
		System.out.printf("Length in kilometer is %f%n",kilometer);
	}
}

/*output
 C:\Java_September>javac Converter.java

C:\Java_September>java Converter 100000
Length in meter is 1000.000000
Length in kilometer is 10.000000

*/