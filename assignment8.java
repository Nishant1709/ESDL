/*Problem Statement:
Alice loves solving puzzles and recently found an old parchment containing a secret message.
However, the message is hidden within a much longer string of gibberish. She knows the hidden
message is a substring, and she wants to find all the starting indices where it appears in the larger
string. Help Alice locate every occurrence of a given substring (pattern) within a longer string (text)?
Use efficient algorithms such as Knuth-Morris-Pratt (KMP) or Rabin-Karp for optimal performance.
 */
import java.util.*;

public class assignment8 {

    void kmpSearch(String text, String pat) {
        int n = text.length();
        int m = pat.length();

        int lps[] = new int[m];
        buildLPS(pat, lps);

        int i = 0, j = 0; // i for text, j for pattern

        System.out.print("Pattern found at index: ");
        while(i < n) {
            if(text.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
            }

            if(j == m) {
                System.out.print((i - j) + " ");
                j = lps[j - 1];
            }
            else if(i < n && text.charAt(i) != pat.charAt(j)) {
                if(j != 0) {
                    j = lps[j - 1];
                } 
                else {
                    i++;
                }
            }
        }
    }

    void buildLPS(String pat, int lps[]) {
        int len = 0;
        int i = 1;
        lps[0] = 0;

        while(i < pat.length()) {
            if(pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }
            else {
                if(len != 0) {
                    len = lps[len - 1];
                }
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();

        System.out.println("Enter pattern:");
        String pat = sc.nextLine();

        assignment8 obj = new assignment8();
        obj.kmpSearch(text, pat);
    }
}
