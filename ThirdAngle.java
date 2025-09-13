/*
Q9. Write a java program to enter two angles of a triangle and find the third angle. 
*/

class ThirdAngle
{
	public static void main(String args[])
	{
		int FirstAngle = Integer.parseInt(args[0]);
		int SecondAngle= Integer.parseInt(args[1]);
		int ThirdAngle = 180-FirstAngle-SecondAngle;
		
		System.out.printf("Third Angle is of %d degrees",ThirdAngle);
	}
}

/*
Output:

C:\Java_September>javac ThirdAngle.java

C:\Java_September>java ThirdAngle 40 80
Third Angle is of 60 degrees
*/