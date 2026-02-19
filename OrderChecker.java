/************************************************************************
 * OrderChecker.java
 * 
 * This program checks if a given array of integers are in strictly decreasing order. 
 ************************************************************************/

// Returns true if the array elements are in strictly decreasing order
public class OrderChecker 
{ 
    // This method includes a for loop that checks if two consecutive numbers are in decreasing order 
    public static boolean strictlyDecreasing(int[] arr) 
    {
        // Loop through the array starting from the second element 
        for (int i = 1; i < arr.length; i++) 
        {
             
            if (arr[i] >= arr[i - 1]) 
            {
                return false; // The program returns false if the previous value is not greater than the ith value
            }
        }
        return true; return true; // All elements satisfy strictly decreasing order
    }

    public static void main(String[] args) 
    {
        // Example test cases
        int[][] exampleTests = 
        {
            {100, 56, 24},     // Expected: true
            {40, 10, 20},      // Expected: false
            {50, 45, 45, 22, 17}, // Expected: false
            {9, 7, 5, 3, 1},   // Expected: true
            {100, 90, 80, 70}, // Expected: true
            {5, 5, 3, 1},      // Expected: false
            {10, 5}            // Expected: true
        };

        // Test each case
        for (int i = 0; i < exampleTests.length; i++) 
        {
            // 
            System.out.print("Test case " + (i + 1) + ": ");
            System.out.println(strictlyDecreasing(exampleTests[i]));
        }
    }
}
