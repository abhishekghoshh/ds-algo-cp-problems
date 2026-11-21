package com.problems.array;

import java.util.ArrayList;
import java.util.List;

/*
 * Problem link
 * https://www.naukri.com/code360/problems/superior-elements_6783446
 *
 *
 * solution link
 * https://www.youtube.com/watch?v=cHrH9CQ8pmY
 *
 * https://takeuforward.org/data-structure/leaders-in-an-array/
 * */
public class LeadersInAnArray {
    public static void main(String[] args) {
        type1();
        type2();
    }

    // optimized approach
    // We will traverse the array from right to left
    // we will keep track of the max value
    // if the current value is greater than the max then is greater than all the right
    private static void type2() {
        int[] nums = {1, 2, 3, 2};
        List<Integer> answer = superiorElements2(nums);
        System.out.println(answer);
    }

    private static List<Integer> superiorElements2(int[] nums) {
        int n = nums.length;
        List<Integer> answer = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] > max) {
                max = nums[i];
                answer.add(max);
            }
        }
        return answer;
    }

    // brute force approach
    // time complexity O(n^2)
    // space complexity O(1)
    private static void type1() {
        int[] nums = {1, 2, 3, 2};
        List<Integer> answer = superiorElements1(nums);
        System.out.println(answer);
    }

    private static List<Integer> superiorElements1(int[] nums) {
        int n = nums.length;
        List<Integer> answer = new ArrayList<>();
        for (int i = n - 1; i >= 0; i--) {
            boolean isGreaterThanAllRight = true;
            for (int j = i + 1; j < n; j++) {
                if (nums[i] <= nums[j]) {
                    isGreaterThanAllRight = false;
                    break;
                }
            }
            if (isGreaterThanAllRight) answer.add(nums[i]);
        }
        return answer;
    }
}
