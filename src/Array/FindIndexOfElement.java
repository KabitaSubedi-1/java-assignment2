package Array;

public class FindIndexOfElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = {10, 20, 30, 40, 50};
        int elementToFind = 40;
        int index = -1;   // -1 means "not found"

        // Loop to find the index
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == elementToFind) {
                index = i;
                break;   // stop once found
            }
        }

        // Output result
        if (index != -1) {
            System.out.println("Element " + elementToFind + " found at index: " + index);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}