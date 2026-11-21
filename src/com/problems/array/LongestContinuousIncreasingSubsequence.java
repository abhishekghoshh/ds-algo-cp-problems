package com.problems.array;

/*
 * Problem link:
 * https://leetcode.com/problems/longest-continuous-increasing-subsequence
 *
 * Solution link:
 *
 * */
public class LongestContinuousIncreasingSubsequence {
    public static void main(String[] args) {
        type1();
        type2();
        type3();
    }

    // same as type2 method
    // just here, we will reduce the line number
    private static void type3() {
        int[] nums = {1, 3, 5, 4, 7};
        int max = findLengthOfLCIS3(nums);
        System.out.println(max);
    }

    private static int findLengthOfLCIS3(int[] nums) {
        int max = 0;
        int count = 0;
        int prev = Integer.MIN_VALUE;
        for (int num : nums) {
            // prev < num means we are in the increasing subsequence, else we will start a new subsequence
            if (prev < num) count++;
            else count = 1;
            prev = num;
            max = Math.max(max, count);
        }
        return max;
    }

    // optimized approach
    private static void type2() {
        int[] nums = {1, 3, 5, 4, 7};
        int max = findLengthOfLCIS2(nums);
        System.out.println(max);
    }

    private static int findLengthOfLCIS2(int[] nums) {
        int max = 0;
        int count = 0;
        int prev = Integer.MIN_VALUE;
        for (int num : nums) {
            // prev < num means we are in the increasing subsequence
            if (prev < num) {
                prev = num;
                count++;
            } else {
                // prev > num means increasing subsequence is over
                prev = num;
                count = 1;
            }
            max= Math.max(max, count);
        }
        return max;
    }

    // brute force approach
    // using 2 loops
    private static void type1() {
        int[] nums = {1, 3, 5, 4, 7};
        int max = findLengthOfLCIS1(nums);
        System.out.println(max);
    }

    private static int findLengthOfLCIS1(int[] nums) {
        return -1;
    }
}
