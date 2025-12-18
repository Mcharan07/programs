// File: Main.java
import math.Addition;

public class Main {
    public static void main(String[] args) {
        // Create an object of the Addition class
        Addition addition = new Addition();
        
        // Call the add method and print the result
        int result = addition.add(10, 20);
        System.out.println("The sum is: " + result);
    }
}
