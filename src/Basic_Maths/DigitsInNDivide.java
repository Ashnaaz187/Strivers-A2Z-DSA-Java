
package Basic_Maths;

import java.util.Scanner;

public class DigitsInNDivide {

    public int divisibleByDigits(String s) {

        // Initialize count to store the number of divisible digits
        int count = 0;

        // Visit each digit in the String
        for (int i = 0; i < s.length(); i++) {

            // Convert character into integer
            int digit = s.charAt(i) - '0';

            // Check digit is not zero
            if (digit != 0) {

                // Check whether the original number is divisible by digit
                int remainder = 0;

                // Calculate remainder of the entire number divided by digit
                for (int j = 0; j < s.length(); j++) {
                    int currentDigit = s.charAt(j) - '0';

                    remainder = (remainder * 10 + currentDigit) % digit;
                }

                // If remainder is zero, digit divides the number
                if (remainder == 0) {
                    count++;
                }
            }
        }

        // Return total count
        return count;
    }

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Create class object
        DigitsInNDivide obj = new DigitsInNDivide();

        // Take input
        System.out.println("Enter a number:");
        String s = sc.nextLine();

        // Call method
        int result = obj.divisibleByDigits(s);

        // Display result
        System.out.println("Number of divisible digits: " + result);

        sc.close();
    }
}
