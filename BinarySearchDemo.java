import java.util.Scanner;
class BinarySearchDemo
{
	public static void main(String args[])
	{
		int n,i,num,first,middle,last;
		int a[]=new int[20];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number of elements:");
		n=sc.nextInt();
		System.out.println("enter the elements in sorted order:");
		for(i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the element you search for:");
		num=sc.nextInt();
		first=0;
		last=n-1;
		middle=(first+last)/2;
		while(first<=last)
		{
			if(a[middle] < num)
			{
				first = middle+1;
			}
			else if(a[middle] == num)
			{
				System.out.println("number found");
				break;
			}
			else
			{
				last = middle - 1;
			}
			middle=(first+last)/2;
		}
			if(first > last)
			{
				System.out.println("number not found");
			}
		
	}
}