import java.util.Scanner;
class AgeException extends Exception
{
	AgeException(String message)
	{
		super(message);
	}
}
class AgeChecker
{
	public static void validAge(int age) throws AgeException
	{
		if(age<0)
			throw new AgeException("negative value not valid :"+age);
		else if(age<18)
			throw new AgeException("you are not eligible :"+age);
		else
			throw new AgeException("you are eligible :"+age);
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		try
		{
			System.out.println("enter age:");
			int age=sc.nextInt();
			validAge(age);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}
}