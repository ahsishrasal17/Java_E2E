package org.ashish.learning.Problem_Solving.Arrays;

public class Pivotindex {
    static void main() {
        int[] arr = {1,7,3,6,5,6};
        int result = pivot(arr);
        System.out.println(result);
    }

    static int pivot(int[] nums){
        int sum = 0;
        for(int num : nums){
            sum += num;
        }

        int runningSum = 0;
        for(int i=0; i<nums.length; i++){
            runningSum += nums[i-1];

            int endSum = sum - runningSum - nums[i];

            if (endSum == runningSum){
                return i;
            }
        }
        return 0;
    }
}
