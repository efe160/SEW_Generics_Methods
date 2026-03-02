public class GenericUtilsTest {

    public static void main(String[] args) {

        // Test reverse with Integer array
        Integer[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Original Integer array:");
        printArray(numbers);

        GenericUtils.reverse(numbers);

        System.out.println("Reversed Integer array:");
        printArray(numbers);


        // Test reverse with String array
        String[] words = {"Java", "Generics", "Are", "Powerful"};
        System.out.println("\nOriginal String array:");
        printArray(words);

        GenericUtils.reverse(words);

        System.out.println("Reversed String array:");
        printArray(words);


        // Test sum method
        Double[] doubleValues = {2.5, 3.5, 4.0};
        Integer[] intValues = {10, 20, 30};

        double sumDoubles = GenericUtils.sum(doubleValues);
        double sumIntegers = GenericUtils.sum(intValues);

        System.out.println("\nSum of Double array: " + sumDoubles);
        System.out.println("Sum of Integer array: " + sumIntegers);
    }

    /**
     * Helper method to print any generic array.
     */
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}