package org.ashish.learning.DSAPatterns;

import java.util.*;

public class LC350IntersectionOfTwoArrays {

    static void main() {
        int[] arr1 = {1, 2, 2, 1};
        int[] arr2 = {2, 2};
        int[] result = intersection(arr1, arr2);
        System.out.println("Intersection Of 2 Array's is: " + Arrays.toString(result));
    }

    static int[] intersection(int[] nums1, int[] nums2){

        if(nums1.length > nums2.length){
            return intersection(nums2, nums1);
        }

        Map<Integer, Integer> counts = new HashMap<>();
        for(int num : nums1){
            counts.put(num, counts.getOrDefault(num, 0)+1);
        }

        List<Integer> intersectionList = new ArrayList<>();
        for(int num : nums2){
            int count = counts.getOrDefault(num, 0);
            if(count > 0){
                intersectionList.add(num);
                counts.put(num, count-1);
            }
        }

        int[] result = new int[intersectionList.size()];
        int i = 0;
        for(int num : intersectionList){
            result[i++] = num;
        }
        return result;
    }
}
