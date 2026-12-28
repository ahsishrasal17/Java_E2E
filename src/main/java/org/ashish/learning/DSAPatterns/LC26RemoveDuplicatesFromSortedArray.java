package org.ashish.learning.DSAPatterns;

public class LC26RemoveDuplicatesFromSortedArray {
    static void main() {
        int[] arr = {0,0,1,1,1,2,2,3,3,4};
        int result = sortedArray(arr);
        System.out.println("Count of Unique Elements is: " + result);
    }

    static int sortedArray(int[] nums){
        int left = 1;

        for(int right=1; right<nums.length; right++){
            if(nums[left-1] != nums[right]){
                nums[left] = nums[right];
                left++;
            }
        }
        return left;
    }
}
