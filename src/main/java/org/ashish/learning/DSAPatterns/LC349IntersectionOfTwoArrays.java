package org.ashish.learning.DSAPatterns;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LC349IntersectionOfTwoArrays {

    static void main() {
        int[] arr1 = {4,9,5};
        int[] arr2 = {9,4,9,8,4};
        int[] result = intersect(arr1, arr2);
        System.out.println("Intersection Of 2 Array's is: " + Arrays.toString(result));
    }

    static int[] intersect(int[] nums1, int[] nums2){
        Set<Integer> set1 = new HashSet<>();

        for(int num : nums1){
            set1.add(num);
        }

        Set<Integer> intersectionSet = new HashSet<>();
        for(int num : nums2){
            if(set1.contains(num)){
                intersectionSet.add(num);
            }
        }

        int[] result = new int[intersectionSet.size()];
        int i = 0;
        for(int num : intersectionSet){
            result[i++] = num;
        }
        return result;
    }
}
