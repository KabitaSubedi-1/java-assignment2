package Array;

public class RemoveElementFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {10, 20, 30, 40, 50};
        int elementToRemove = 30;

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != elementToRemove) {
                count++;
            }
        }

        int[] newArr = new int[count];
        int index = 0;

        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != elementToRemove) {
                newArr[index] = arr[i];
                index++;
            }
        }      
        System.out.println("Array after removing " + elementToRemove + ":");
        for (int num : newArr) {
            System.out.print(num + " ");
        }
  }

}
