package Array;

public class CheckValueInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {10, 20, 30, 40, 50};
        int valueToFind = 30;
        boolean found = false;

        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == valueToFind) {
                found = true;
                break;   // stop searching once found
            }
        }

        
        if (found) {
            System.out.println("Value " + valueToFind + " is present in the array.");
        } else {
            System.out.println("Value " + valueToFind + " is NOT present in the array.");
        }
    }
}


