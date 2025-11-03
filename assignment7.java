/*Problem Statement:
Computations and Programs:
Students are expected to solve a problem statement to demonstrate Computations and loops. */
import java.util.*;

public class assignment7 {

    int num;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        num = sc.nextInt();
    }

    void checkPalindrome() {
        int n = num;
        int rev = 0, r;

        while(n > 0) {
            r = n % 10;       // get last digit
            rev = rev * 10 + r; // build reverse
            n = n / 10;       // remove last digit
        }

        if(rev == num) {
            System.out.println(num + " is a Palindrome Number");
        } else {
            System.out.println(num + " is NOT a Palindrome Number");
        }
    }

    public static void main(String args[]) {
        assignment7 obj = new assignment7();
        obj.input();
        obj.checkPalindrome();
    }
}
