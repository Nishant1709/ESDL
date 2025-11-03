
// Assignment 11: Sliding Window / Two Pointer
// Find longest subarray with sum <= K

import java.util.*;

public class assignment11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter value of K: ");
        int k = sc.nextInt();

        int left = 0;
        int sum = 0;
        int maxLen = 0;

        for(int right = 0; right < n; right++) {
            sum += arr[right];

            // shrink window if sum exceeds k
            while(sum > k) {
                sum -= arr[left];
                left++;
            }

            // update max length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        System.out.println("Longest subarray length = " + maxLen);
    }
}
