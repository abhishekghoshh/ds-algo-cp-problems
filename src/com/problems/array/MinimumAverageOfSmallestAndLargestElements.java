package com.problems.array;

import java.util.Arrays;
import java.util.PriorityQueue;

/*
 * Problem link :
 * https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/description/
 *
 * Solution link :
 *
 */

// Tags: Sorting, Two Pointer, swap-sort, Cycle-Detection-Using-Tortoise-Method
public class MinimumAverageOfSmallestAndLargestElements {
    public static void main(String[] args) {
        type1();
        type2();
        type3();
    }

    // Optimized approach
    // we can use two pointers approach,
    // we can use the same array, we just need to sort it to find the smallest element on the left side
    // and the largest elements on the right side.
    // so we will use two pointers at the start and the end and traverse the array
    private static void type3() {
        int[] nums = {7, 8, 3, 4, 15, 13, 4, 1};
        double min = minimumAverage3(nums);
        System.out.println(min);
    }

    private static double minimumAverage3(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        double min = nums[n - 1];
        while (left < right) {
            double avg = ((double) (nums[left] + nums[right])) / 2;
            min = Math.min(min, avg);
            left++;
            right--;
        }
        return min;
    }

    // store the smallest and largest n/2 numbers in 2 heaps simultaneously
    // then pop from heap and take average
    // max heap for storing n/2 smallest element and min for storing n/2 largest elements
    private static void type2() {
        int[] nums = {7, 8, 3, 4, 15, 13, 4, 1};
        double min = minimumAverage2(nums);
        System.out.println(min);
    }

    private static double minimumAverage2(int[] nums) {
        // it will store the n/2 smallest elements
        PriorityQueue<Double> minHeap = new PriorityQueue<>();
        // it will store the n/2 largest elements
        PriorityQueue<Double> maxHeap = new PriorityQueue<>((a, b) -> Double.compare(b, a));
        int n = nums.length;
        int half = n / 2;
        for (int num : nums) {
            // it will only store the n/2 elements
            minHeap.offer((double) num);
            if (minHeap.size() > half) minHeap.poll();

            maxHeap.offer((double) num);
            if (maxHeap.size() > half) maxHeap.poll();
        }
        double min = Double.MAX_VALUE;
        while (!minHeap.isEmpty() && !maxHeap.isEmpty()) {
            double avg = (maxHeap.poll() + minHeap.poll()) / 2;
            min = Math.min(min, avg);
        }
        return min;
    }

    // brute force approach,
    // find the smallest and largest number from the array and remove it from the array.
    // do this for n/2 times
    // use a visited array to mark the current smallest and largest number,
    // and skip these in the next iteration
    private static void type1() {
    }


}
