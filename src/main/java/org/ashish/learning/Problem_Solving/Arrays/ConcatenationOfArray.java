package org.ashish.learning.Problem_Solving.Arrays;

import java.util.Arrays;

public class ConcatenationOfArray {
    static void main() {
        int[] arr= {1,2,1};
        int[] result = concat(arr);
        System.out.println(Arrays.toString(result));
    }

    static int[] concat(int[] nums){
        int[] ans = new int[nums.length * 2];
        int half = nums.length;
        int count = 0;
        for(int i=0; i<nums.length;i++){
            ans[count] = nums[i];
            ans[half] = nums[i];
            half++;
            count++;
        }

        return ans;
    }
}
