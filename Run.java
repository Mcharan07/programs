// Step 1: Define the User-Defined Exception
class AgeNotValidException extends Exception {
    // Constructor that accepts a message
    public AgeNotValidException(String message) {
        super(message); // Pass the message to the superclass constructor
    }
}

// Main class to test the user-defined exception
public class Main {
    public static void main(String[] args) {
        // Test case: Age validation
        try {
            int age = 15; // Let's assume age is inputted as 15
            validateAge(age);
        } catch (AgeNotValidException e) {
            // Handle the exception
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Another test case: Valid age
        try {
            int age = 20; // Valid age (greater than or equal to 18)
            validateAge(age);
            System.out.println("Age is valid: " + age);
        } catch (AgeNotValidException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    // Method to validate the age
    public static void validateAge(int age) throws AgeNotValidException {
        // If age is less than 18, throw the custom exception
        if (age < 18) {
            throw new AgeNotValidException("Age must be 18 or older. Invalid age: " + age);
        }
    }
}
