package org.ashish.learning.Problem_Solving.Map;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicate2 {
    static void main() {
        int[] arr = {1,2,3,1};
        int k =3;
        boolean result = containsDuplicate(arr, k);
        System.out.println(result);
    }

    static boolean containsDuplicate(int[] nums, int k){
        Map<Integer, Integer> entry = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            Integer previousIndex = entry.get(nums[i]);

            if(previousIndex != null && i - previousIndex <= k){
                return true;
            }
            entry.put(nums[i], i);
        }
        return false;
    }
}
