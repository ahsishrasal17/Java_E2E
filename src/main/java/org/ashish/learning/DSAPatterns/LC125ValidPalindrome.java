package org.ashish.learning.DSAPatterns;

import java.util.Locale;

public class LC125ValidPalindrome {

    static void main() {
        String str = "A man, a plan, a canal: Panama";
        boolean result = isPalindrome(str);
        System.out.println("Is String Palindrome: " + result    );
    }

    static boolean isPalindrome(String str){
        StringBuilder cleaned = new StringBuilder();
        for(int i=0; i<str.length(); i++){
            if(Character.isLetterOrDigit(str.charAt(i))){
                cleaned.append(Character.toLowerCase(str.charAt(i)));
            }
        }

        int left = 0;
        int right = cleaned.length()-1;

        while(left<right){
            if(cleaned.charAt(left) != cleaned.charAt(right)){
                return false;
            }else{
                left++;
                right--;
            }
        }
        return true;
    }
}
