import java.io.*;
import java.util.*;
 class DivisorCounter {
    public static int countDivisors(int n) {
        int count = 0;
        int root = (int)Math.sqrt(n);
        for (int i = 1; i <= root; i++) {
            if (n % i == 0) {
                if (i == n / i) {
                    count += 1; 
                } else {
                    count += 2; 
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int N = 12;
        System.out.println("Number of divisors of " + N + " is: " + countDivisors(N));
    }
}
