class BuiltinExceptions {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; // This will cause an ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing 4th element: " + numbers[3]); 
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds.");
        }
        try {
            String str = null;
            System.out.println("Length of string: " + str.length()); 
        } catch (NullPointerException e) {
            System.out.println("Error: Attempting to access a method on a null object.");
        }
        try {
            String input = "abc";
            int number = Integer.parseInt(input); 
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
        }
    }
}
