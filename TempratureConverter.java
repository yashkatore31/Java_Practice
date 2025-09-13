/*Q7. Write a java program to enter temperature in Fahrenheit and convert to Celsius.
Formula :- cel = (fah - 32) * 5 / 9;
*/

class TempratureConverterFtoC
{
	public static void main(String args[])
	{
		int fah = Integer.parseInt(args[0]);
		int celsius = (fah - 32) * 5 / 9;
		System.out.printf("Temprature in Celsius is %d%n",celsius);
	}
	
}

/* C:\Java_September>javac TempratureConverter.java

C:\Java_September>java TempratureConverter 68
Temprature in Celsius is 20

C:\Java_September>

*/