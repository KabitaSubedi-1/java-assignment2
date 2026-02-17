package Array;

public class MaxMinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = {25, 11, 45, 7, 89, 2};

        
        int max = numbers[0];
        int min = numbers[0];

        
        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
            }

            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

       
        System.out.println("Maximum value = " + max);
        System.out.println("Minimum value = " + min);
    }

}
