package org.ashish.learning.DSAPatterns;

public class LC28IndexOfFirstOccurence {
    static void main() {
        String haystack = "abc";
        String needle = "c";
        int result = firstOccurenceindex(haystack, needle);
        System.out.println("Index of first occurence is: " + result);
    }

    static int firstOccurenceindex(String hayStack, String needle){
        int n = hayStack.length();
        int m = needle.length();

        if(m>n){
            return -1;
        }

        if(m==1 && n==1 && hayStack.charAt(0) == needle.charAt(0)){
            return 0;
        }

        for(int i=0; i<=n-m;i++){
            int j=0;
            while(j<m && hayStack.charAt(i + j) == needle.charAt(j)){
                j++;
            }

            if(j == m){
                return i;
            }
        }
        return -1;
    }
}
