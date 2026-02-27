public class GenericUtils {

    /**
     * Reverses the given array in-place.
     * No new array is created.
     *
     * @param array the array to reverse
     * @param <T>   the type of the array elements
     */
    public static <T> void reverse(T[] array) {
        if (array == null) {
            return;
        }

        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            // Swap elements
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }

    /**
     * Calculates the sum of all elements in the array.
     * Only subclasses of Number are allowed.
     *
     * @param array the array containing numeric values
     * @param <T>   type that extends Number
     * @return the sum as double
     */
    public static <T extends Number> double sum(T[] array) {
        if (array == null) {
            return 0.0;
        }

        double total = 0.0;

        for (T element : array) {
            if (element != null) {
                total += element.doubleValue();
            }
        }

        return total;
    }
}
