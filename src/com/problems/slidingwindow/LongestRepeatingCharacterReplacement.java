package com.problems.slidingwindow;

import java.util.Arrays;
/*
 *
 * problem links :
 * https://leetcode.com/problems/longest-repeating-character-replacement/description/
 * https://neetcode.io/problems/longest-repeating-substring-with-replacement
 * https://www.naukri.com/code360/problems/longest-repeating-substring_980523
 *
 * Solution link :
 * https://www.youtube.com/watch?v=_eNhaDCr6P0
 * https://www.youtube.com/watch?v=gqXU1UyA8pk
 *
 * https://neetcode.io/solutions/longest-repeating-character-replacement
 * */


// Tags: Array, Sliding window
public class LongestRepeatingCharacterReplacement {


    /*
     * You are given a string s and an integer k. You can choose any character of the string and
     * change it to any other uppercase English character. You can perform this operation at most k times.
     *
     * Return the length of the longest substring containing the same letter you can get after performing the above operations.
     *
     * */

    /*
     * You should aim for a solution with O(n) time and O(m) space,
     * where n is the length of the given string and m is the number of unique characters in the string.
     * Which characters would you replace in a string to make all its characters unique? Can you think with respect to the frequency of the characters?
     * It is always optimal to replace characters with the most frequent character in the string. Why?
     * Because using the most frequent character minimizes the number of replacements required to make all characters in the string identical.
     * How can you find the number of replacements now?
     *
     * The number of replacements is equal to the difference between the length of the string and the frequency of the most frequent character in the string.
     * A brute force solution would be to consider all substrings, use a hash map for frequency counting,
     * and return the maximum length of the substring that has at most k replacements. This would be an O(n^2) solution. Can you think of a better way?
     *
     * We can use the sliding window approach. The window size will be dynamic, and we will shrink the window when the number of replacements exceeds k.
     * The result will be the maximum window size observed at each iteration.
     * */


    /*
    * Pattern Signal: "Longest contiguous substring/subarray with at most k violations/replacements" →
    * Sliding Window (non-shrinking optimization when only maximum length is needed).
    *
    * */
    public static void main(String[] args) {
        type1();
        type2();
        type3();
    }


    // Best Practical Approach (Sliding Window with Monotonic maxFreq)
    // Only change from the last approach is that, previously we were calculating the max frequency everytime we shrink the window,
    // but here we will not calculate it everytime

    // Underlying Insight: We only care about finding a window strictly larger than the best valid window found so far.
    // A larger valid window requires a strictly larger maxFreq
    // (since windowLen - maxFreq <= k implies windowLen <= maxFreq + k).
    // Therefore, we never need to decrement maxFreq when shrinking left! If the window becomes invalid,
    // we shift left by 1, keeping the window size constant until a new character pushes maxFreq higher.
    // so the maxFreq will be monotonically increasing using the outer loop

    // Complexity:
    // - Time: O(N), independent of the alphabet size
    // - Space: O(1) for ASCII characters,
    //      for Unicode characters it will be O(m) where m is the number of unique characters in the string
    //
    // Trade-off:
    // maxFreq is not recalculated after shrinking the window. It acts as a high-water mark,
    // so a stale value may be greater than the true frequency in the current window.
    // This is intentional: the window never needs to shrink below the best valid length
    // already found.
    private static void type3() {
        String s = "BAAAB";
        int k = 2;
        int max = characterReplacement3(s, k);
        System.out.println(max);

    }

    private static int characterReplacement3(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[] freq = new int[26];
        int left = 0;
        int max = 0;
        int maxF = 0;
        for (int right = 0; right < n; right++) {
            int idx = arr[right] - 'A';
            freq[idx]++;
            maxF = Math.max(maxF, freq[idx]);
            while ((right - left + 1) - maxF > k) {
                freq[arr[left++] - 'A']--; // decreasing the frequency of the left character and incrementing the left pointer
                // here we will just shrink the window and decrease the frequency
                // we will not recalculate the maxF
                // because that will only decrease the maxF and we don't need to decrease it because
                // we only care about finding a window strictly larger than the best valid window found so far
                // Let the outer loop finds a higher maxFreq
            }
            // Get the length of repeating character..
            max = Math.max(max, (right - left + 1));
        }
        return max;
    }


    // like the previous, but here we will not calculate everytime
    // if this value (right - left + 1) - maxF less than k, that means we can replace the characters to make all the characters same in that range
    // so we will keep expanding the right pointer and calculating the maxF
    // if this value (right - left + 1) - maxF > k then we will shrink the left side and calculate maxF again
    private static void type2() {
        String s = "BAAAB";
        int k = 2;
        int max = characterReplacement2(s, k);
        System.out.println(max);
    }

    private static int characterReplacement2(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[] freq = new int[26];
        int max = 0;
        int maxF = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            int idx = arr[right] - 'A';
            freq[idx]++;
            maxF = Math.max(maxF, freq[idx]);
            // max character changes is more than k, so we will try to shrink the left side
            while ((right - left + 1) - maxF > k) {
                freq[arr[left++] - 'A']--; // decreasing the frequency of the left character and incrementing the left pointer
                maxF = max(freq); // calculating the maximum freq again after shrinking the left side of the window
            }
            // Get the length of repeating character..
            max = Math.max(max, (right - left + 1));
        }
        return max;
    }

    private static int max(int[] freq) {
        int maxF = 0;
        for (int f : freq) {
            maxF = Math.max(maxF, f);
        }
        return maxF;
    }


    // for every index we will try to expand it the characters can be changed
    // into the character which has the max freq in that range
    // For every substring s[i..j], find the most frequent character (maxFreq).
    // The number of replacements needed is (j - i + 1) - maxFreq. If this is <= k, update maxLen.
    private static void type1() {
        String s = "BAAAB";
        int k = 2;
        int max = characterReplacement1(s, k);
        System.out.println(max);

    }

    private static int characterReplacement1(String s, int k) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[] freq = new int[26];
        int max = 0;
        for (int left = 0; left < n; left++) {
            int maxF = 0;
            for (int right = left; right < n; right++) {
                int idx = arr[right] - 'A';
                freq[idx]++;
                maxF = Math.max(maxF, freq[idx]);
                // max character changes is more than k
                if ((right - left + 1) - maxF > k)
                    break;
                max = Math.max(max, (right - left + 1));
            }
            Arrays.fill(freq, 0);
        }
        return max;
    }
}
