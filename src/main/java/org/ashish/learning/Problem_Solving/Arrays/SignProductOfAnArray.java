package org.ashish.learning.Problem_Solving.Arrays;

public class SignProductOfAnArray {
    static void main() {
        int[] arr = {-1,-2,-3,-4,3,2,1};
        int result = product(arr);
        System.out.println(result);
    }

    static int product(int[] nums){
        int product = 1;

        for(int i=0; i< nums.length; i++){
            product *= nums[i];
        }
        int result = signFunc(product);
        return result;
    }

    static int signFunc(int product){
        if(product > 0){
            return 1;
        } else if (product < 0) {
            return -1;
        }else{
            return 0;
        }
    }
}
