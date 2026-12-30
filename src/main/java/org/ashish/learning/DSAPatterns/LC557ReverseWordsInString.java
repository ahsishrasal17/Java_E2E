package org.ashish.learning.DSAPatterns;

public class LC557ReverseWordsInString {

    static void main() {
        String str = "Mr Ding";
        String result = reverse(str);
        System.out.println(result);
    }

    static String reverse(String str){
       char[] chars = str.toCharArray();
       int n = chars.length;
       int start = 0;

       for(int end=0; end<=n; end++){
           if(end == n || chars[end] == ' '){
               reverseWord(chars, start, end-1);
               start = end + 1;
           }
       }

       return new String(chars);
    }

    static void reverseWord(char[] chars, int left, int right){
        while(left < right)
        {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
    }
}
