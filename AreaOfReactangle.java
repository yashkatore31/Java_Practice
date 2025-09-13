/*Q 4. Write a java program to enter length and breadth of a rectangle and find its area.
Formula - area= length * breadth;*/

class AreaOfReactangle
{
	public static void main(String x[])
	{
		float length = Float.parseFloat(x[0]);
		float breadth = Float.parseFloat(x[1]);
		float area = length*breadth;
		
		System.out.printf("Area of Rectangle is %f%n",area);
		
	}
}