package org.ashish.learning.Problem_Solving.Strings;

public class ShuffleString {
    static void main() {
        String s = "codeleet";
        int[] arr = {4,5,6,7,0,2,1,3};
        String result = shuffleString(arr, s);
        System.out.println(result);
    }

    static String shuffleString(int[] nums, String s){
        char[] result = new char[s.length()];

        for(int i=0; i< s.length(); i++){
            int digit = nums[i];
            result[digit] = s.charAt(i);
        }
        return new String(result);
    }
}
