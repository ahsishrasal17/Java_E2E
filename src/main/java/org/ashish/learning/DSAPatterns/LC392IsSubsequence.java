package org.ashish.learning.DSAPatterns;

import java.util.HashMap;
import java.util.Map;

public class LC392IsSubsequence {
    static void main() {
        String s1 = "abc";
        String s2 = "ahbgdc";
        boolean result = isSubsequence(s1, s2);
        System.out.println(result);
    }

    static boolean isSubsequence(String s1, String s2){

        if(s1.length() > s2.length()){
            return isSubsequence(s2, s1);
        }

        int i = 0;
        int j = 0;

        while(i < s1.length() && j < s2.length()){
            if(s1.charAt(i) == s2.charAt(j)){
                i++;
            }
            j++;
        }
        return i == s1.length();
    }
}
