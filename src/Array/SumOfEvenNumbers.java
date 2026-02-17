package Array;

public class SumOfEvenNumbers {

    public static void main(String[] args) {

        int n = 10;   // You can change n to any value
        int sum = 0;

        for (int i = 2; i <= n; i += 2) {
            sum = sum + i;
        }

        System.out.println("Sum of even numbers from 1 to " + n + " = " + sum);
    }
}
