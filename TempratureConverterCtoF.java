/*
Q8. Write a java program to enter temperature in Celsius and convert it into Fahrenheit.
Formula :- fah = (cel * 9 / 5) + 32;
*/

class TempratureConverterCtoF
{
	public static void main(String args[])
	{
		int celsius = Integer.parseInt(args[0]);
		int fahrenheit = (celsius * 9 / 5) + 32;
		System.out.printf("Temprature in Celsius is %d%n",fahrenheit);
	}
}

/*

C:\Java_September>javac TempratureConverterCtoF.java

C:\Java_September>java TempratureConverterCtoF 20
Temprature in Celsius is 68

*/