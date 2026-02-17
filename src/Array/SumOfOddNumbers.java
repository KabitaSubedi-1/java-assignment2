package Array;

public class SumOfOddNumbers {

    public static void main(String[] args) {

        int n = 10;   // You can change n to any value
        int sum = 0;

        for (int i = 1; i <= n; i += 2) {
            sum = sum + i;
        }

        System.out.println("Sum of odd numbers from 1 to " + n + " = " + sum);
    }
}
