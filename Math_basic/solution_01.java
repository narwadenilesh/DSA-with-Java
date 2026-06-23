package Math_basic;

public class solution_01 {
    public static void main(String[] args) {
        int n = 12345;
        int count = 0;

        while (n > 0) {
            count++;
            n /= 10;
        }

        System.out.println("Number of digits = " + count);
    }
}