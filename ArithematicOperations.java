/*Q 3. Write a java program to enter two numbers and perform all arithmetic operations.*/

class ArithematicOperations
{
	public static void main(String args[])
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		
		System.out.printf("Addition is %d%n",a+b);
		System.out.printf("Substraction is %d%n",a-b);
		System.out.printf("Multiplication is %d%n",a*b);
		if(a == 0)
		{ System.out.printf("Not Divided by Zero");
		}else
		{
			System.out.printf("Division is %d%n",b/a);
		}
	}
}