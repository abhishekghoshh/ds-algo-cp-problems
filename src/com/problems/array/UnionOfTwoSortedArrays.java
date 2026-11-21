package com.problems.array;

import com.util.PrintUtl;

import java.util.*;

/*
 * Problem link :
 * https://www.naukri.com/code360/problems/sorted-array_6613259
 *
 * Solution is :
 * https://www.youtube.com/watch?v=wvcQg43_V8U&t=2584s
 *
 * https://takeuforward.org/data-structure/union-of-two-sorted-arrays/
 * */
public class UnionOfTwoSortedArrays {
    public static void main(String[] args) {
        type1();
        type2();
        type3();
    }

    // time complexity O(2*(m+n))
    // exactly same as type2, but here we are using LinkedList instead of ArrayList,
    // so that we can use getLast() method to get the last element of the list in O(1) time.
    private static void type3() {
        int[] arr1 = {1, 3, 4, 5};
        int[] arr2 = {2, 4, 7};
        List<Integer> answer = sortedArray3(arr1, arr2);
        PrintUtl.print(answer);
    }

    private static List<Integer> sortedArray3(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i1 = 0;
        int i2 = 0;
        LinkedList<Integer> answer = new LinkedList<>();
        // add the first element to the list, so that we could avoid list empty check
        if (arr1[0] < arr2[0]) {
            answer.add(arr1[i1++]);
        } else {
            answer.add(arr2[i2++]);
        }
        // now we will traverse both the array and will take the lowest element and add it to the answer list,
        // if it is not already present in the list.
        while (i1 < n1 && i2 < n2) {
            int curr = arr1[i1] < arr2[i2] ? arr1[i1++] : arr2[i2++];
            if (answer.getLast() != curr) {
                answer.add(curr);
            }
        }
        // now we will add the remaining elements of the array
        while (i1 < n1) {
            int curr = arr1[i1++];
            if (answer.getLast() != curr) {
                answer.add(curr);
            }
        }
        while (i2 < n2) {
            int curr = arr2[i2++];
            if (answer.getLast() != curr) {
                answer.add(curr);
            }
        }
        return answer;
    }

    // time complexity O(2(m+n))
    private static void type2() {
        int[] arr1 = {1, 3, 4, 5};
        int[] arr2 = {2, 4, 7};
        List<Integer> answer = sortedArray2(arr1, arr2);
        PrintUtl.print(answer);
    }

    private static List<Integer> sortedArray2(int[] arr1, int[] arr2) {
        List<Integer> answer = new ArrayList<>();
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i1 = 0;
        int i2 = 0;
        while (i1 < n1 && i2 < n2) {
            int item = arr1[i1] < arr2[i2] ? arr1[i1++] : arr2[i2++];
            if (answer.isEmpty() || answer.get(answer.size() - 1) != item)
                answer.add(item);
        }
        while (i1 < n1) {
            int item = arr1[i1++];
            if (answer.isEmpty() || answer.get(answer.size() - 1) != item)
                answer.add(item);
        }
        while (i2 < n2) {
            int item = arr2[i2++];
            if (answer.isEmpty() || answer.get(answer.size() - 1) != item)
                answer.add(item);
        }
        return answer;
    }

    // time complexity O((m+n)log(m+n)) + (m+n))
    private static void type1() {
        int[] arr1 = {1, 3, 4, 5};
        int[] arr2 = {2, 4, 7};
        List<Integer> answer = sortedArray1(arr1, arr2);
        PrintUtl.print(answer);
    }

    private static List<Integer> sortedArray1(int[] arr1, int[] arr2) {
        Set<Integer> set = new TreeSet<>();
        for (int item : arr1)
            set.add(item);
        for (int item : arr2)
            set.add(item);
        return new ArrayList<>(set);
    }
}
