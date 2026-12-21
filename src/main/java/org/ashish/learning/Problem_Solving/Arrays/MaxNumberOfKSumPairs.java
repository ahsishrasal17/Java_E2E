package org.ashish.learning.Problem_Solving.Arrays;

import java.util.Arrays;

public class MaxNumberOfKSumPairs {
    static void main() {
        int[] arr = {1, 2, 3, 4};
        int k = 5;
        int result = max(arr, k);
        System.out.println(result);
    }

    static int max(int[] nums, int k){
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        int maxOp = 0;

        while (left < right){
            if(nums[left] + nums[right] == k){
                left++;
                right--;
                maxOp++;
            }else if (nums[left] + nums[right] < k) {
                left++;
            }else right--;
            }
        return maxOp;
        }
    }

