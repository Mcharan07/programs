import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchExample 
{
	// Binary search function
   	public static int binarySearch(int[] arr, int target)
	{
        	int left = 0;
        	int right = arr.length - 1;
		while (left <= right) 
		{
           		int mid = left + (right - left) / 2;
			// Check if target is present at mid
            		if (arr[mid] == target)
			{
                		return mid; // Target found
            		}
			// If target is greater, ignore the left half
            		if (arr[mid] < target) 
			{
                		left = mid + 1;
            		}
            		// If target is smaller, ignore the right half
            		else 
			{
                		right = mid - 1;
            		}
        	}

        	// Target not found
        	return -1;
    	}
}


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: Sorted list of elements
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " sorted elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int target = scanner.nextInt();

        // Perform binary search
        int result = binarySearch(arr, target);

        // Output the result
        if (result == -1) {
            System.out.println("Element not found.");
        } else {
            System.out.println("Element found at index: " + result);
        }

        scanner.close();
    }

