/*Problem Statement:
To compute the count of numbers co-prime with a given number N using Euler’s Totient */
// Assignment 10: Euler Totient Function (Very Simple Version)
import java.util.*;

public class assignment10 {
    
    public static int gcd(int a, int b) {
        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static int eulerTotient(int n) {
        int count = 0;

        // count numbers that are coprime with n
        for(int i = 1; i <= n; i++) {
            if(gcd(i, n) == 1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number N: ");
        int n = sc.nextInt();

        int result = eulerTotient(n);

        System.out.println("Count of numbers co-prime with " + n + " is: " + result);
    }
}
