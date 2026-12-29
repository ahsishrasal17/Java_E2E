package org.ashish.learning.DSAPatterns;

import java.util.Arrays;

public class LC344ReverseString {

    static void main() {
        char[] straight = {'h', 'e', 'l', 'l', 'o'};
        char[] result = reverse(straight);
        System.out.println("Reversed String is: " + Arrays.toString(result));
    }

    static char[] reverse(char[] reverse){
        int left = 0;
        int right = reverse.length - 1;

        while(left < right){
            char temp = reverse[left];
            reverse[left] = reverse[right];
            reverse[right] = temp;
            left++;
            right--;
        }
        return reverse;
    }
}
