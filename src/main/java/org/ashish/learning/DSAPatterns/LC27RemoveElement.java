package org.ashish.learning.DSAPatterns;

import java.sql.SQLOutput;

public class LC27RemoveElement {
    static void main() {
        int[] arr = {0,1,2,2,3,0,4,2};
        int k = 2;
        int result = removeElement(k, arr);
        System.out.println("COunt of Array after removing K is: " + result);
    }

    static int removeElement(int k, int[] nums){
        int left = 0;

        for(int right=0; right<nums.length;right++){
            if(nums[right] != k){
                nums[left] = nums[right];
                left++;
            }
        }
        return left;
    }
}
