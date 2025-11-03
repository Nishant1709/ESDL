/*Problem Statement:
Write a program that constructs the suffix array for the given string. A single string S of length 1 ≤ |S|
≤ 10^5, consisting of lowercase English letters. */

// Assignment 9: Suffix Array Construction (Very Simple Version)
import java.util.*;

public class assignment9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        int n = s.length();

        // Array to store suffix and its starting index
        String[] suffixes = new String[n];
        Integer[] index = new Integer[n];

        // Creating all suffixes
        for(int i = 0; i < n; i++) {
            suffixes[i] = s.substring(i);
            index[i] = i; // store starting index
        }

        // Sorting suffixes along with index
        Arrays.sort(index, (a, b) -> suffixes[a].compareTo(suffixes[b]));

        // Printing suffix array
        System.out.println("Suffix Array:");
        for(int i = 0; i < n; i++) {
            System.out.print(index[i] + " ");
        }
    }
}
