package com.victormello.rotatearray;

import java.util.Arrays;

/**
 * Big O = O(n) -> linear
 *
 */

public class Solution {
    static void main(String[] args) {

        int[] numbers = new int[]{1, 2, 3, 4, 5, 6, 7}; // O(1)

        rotate(numbers, 3); // O(n)

        System.out.println(Arrays.toString(numbers));
    }

    public static void rotate(int[] nums, int k) {
        k %= nums.length; // 0(1)
        reverse(nums, 0, nums.length - 1); // O(n)
        reverse(nums, 0, k - 1); // O(k)
        reverse(nums, k, nums.length - 1); // O(n - k)
    }

    public static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
