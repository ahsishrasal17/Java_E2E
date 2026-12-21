package org.ashish.learning.Problem_Solving.Arrays;

public class ShuffleTheArray {

    static void main() {
        int[] arr = {2,5,1,3,4,7};
        int num = 3;
        int[] result = shuffle(arr, num);
        for(int i  : result){
            System.out.println(i);
        }
    }

    static int[] shuffle(int[] nums, int k){
        int[] result = new int[nums.length];

       for(int i=0; i<k; i++){
           result[2 * i] = nums[i];
           result[2 * i + 1] = nums[k + i];
       }
       return result;
    }
}
