/* Q 5. Write a java program to enter radius of a circle and find its diameter,area and circumference.
Formula :-
diameter=2 * radius;
circumference = 2 * 3.14 * radius; area = 3.14 * radius * radius; */

class Circle
{
	public static void main(String x[])
	{
		float radius = Float.parseFloat(x[0]);
		double diameter = 2*radius;
		double circumference = 2*3.14*radius;
		double area = 3.14*radius*radius;
		
		System.out.printf("Daimeter of circle is %f%nCircumference of circle is %f%narea of Circle is %f", diameter,circumference,area);
	}
}