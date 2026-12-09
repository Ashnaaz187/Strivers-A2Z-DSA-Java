
package Basic_Maths; // Package name where this Java class belongs

import java.util.Scanner; // Imports Scanner class to take input from the user

public class CountDigits781 {

    // Method to count the number of digits in the given number n
    public int CountDigits(int n) {

        // Special case: 0 itself contains exactly one digit
        if (n == 0) {
            return 1; // Return 1 immediately without executing the loop
        }

        // Initialize count to 0 because we haven't counted any digits yet
        int count = 0;

        // Repeat the loop while n is greater than 0
        // n = n / 10 removes the last digit after every iteration
        for (count = 0; n > 0; n = n / 10) {

            // Increase count by 1 for every digit removed
            count++;
        }

        // Return the total number of digits counted
        return count;
    }

    public static void main(String[] args) {

        // Create a Scanner object to accept input from the keyboard
        Scanner sc = new Scanner(System.in);

        // Create an object of CountDigits781 to call its non-static method
        CountDigits781 c = new CountDigits781();

        // Ask the user to enter a number
        System.out.println("Enter the number:");

        // Read the integer entered by the user and store it in n
        int n = sc.nextInt();

        // Call CountDigits() method and pass n as an argument
        // Store the returned digit count in the result variable
        int result = c.CountDigits(n);

        // Display the total number of digits
        System.out.println("The number of digits is: " + result);

        // Close the Scanner object after taking input
        sc.close();
    }
}
