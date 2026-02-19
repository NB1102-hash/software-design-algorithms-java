/************************************************************************
 * DifferenceFinder.java
 * 
 * This program searches for two entries in an array, with a difference of five. 
 ************************************************************************/
 
public class DifferenceFinder 
{
    public static void finderMethod(int[] array) 
    {
        int size = array.length;
        boolean found = false;
        
        // Outer loop to iterate through each element of the array 
        for (int i=0; i<size-1; i++) 
        {
            // Inner loop to compare the current element with all the following elements
            for (int j=i+1; j<size; j++) 
            {
                // Check if the absolute difference between two elements is 5 
                if ((array[i] - array[j] == 5) || (array[i] - array[j] == -5)) 
                {
                    if(!found)
                    {
                        // Print a message only once when the first pair has been found
                        System.out.println("The entries that differ by 5 are:");
                        found = true; // Set to true to indicate a pair has been found
                    }
                    // Print the pair of numbers with a difference of five
                    System.out.println(array[i] + " and " + array[j]);
                }    
            }
            
        }
    
    // If no pair with a difference of five is found, print this message 
    if (!found) 
    {
        System.out.println("No two entries differ by 5");    
    }
}    

    public static void main(String[] args) 
    {
        // Example test cases
        int[][] testExamples = 
        {
            {1, 9, 5, 4}, // Contains one pair that differ by five
            {1, 6, 11, 8, 3},  // Contains values that differ by five
            {10, 15, 20, 25, 5},   // Contains values that differ by five
            {1, 2, 3, 4},       // No values differing by five
        };

        // Run tests
        for (int i = 0; i < testExamples.length; i++) 
        {
            System.out.println("\nTest case " + (i + 1) + ":");
            finderMethod(testExamples[i]);
        }
    }
}     
