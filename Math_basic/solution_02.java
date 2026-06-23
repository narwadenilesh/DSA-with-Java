package Math_basic;

public class solution_02 {
    public static void main(String[] args) {
        int n = 1234567;
        int count = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 != 0) {
                count++;
            }

            n /= 10;
        }

        System.out.println("Odd digits count = " + count);
    }
}