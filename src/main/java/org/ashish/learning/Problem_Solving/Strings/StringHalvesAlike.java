package org.ashish.learning.Problem_Solving.Strings;

public class StringHalvesAlike {
    static void main() {
        String str = "book";
        boolean result = havlesAlike(str);
        System.out.println(result);
    }

    static boolean havlesAlike(String str){
        int half = str.length()/2;
        String firstHalf = str.substring(0,half);
        String secondHalf = str.substring(half);
        int count1 = 0;
        int count2 = 0;

        for(int i=0; i<firstHalf.length();i++){
            if(firstHalf.charAt(i) == 'a' || firstHalf.charAt(i) == 'e' ||
                    firstHalf.charAt(i) == 'i' || firstHalf.charAt(i) == 'o' ||
                    firstHalf.charAt(i) == 'u'){
                count1++;
            }
        }

        for(int i=0; i<secondHalf.length();i++){
            if(secondHalf.charAt(i) == 'a' || secondHalf.charAt(i) == 'e' ||
                    secondHalf.charAt(i) == 'i' || secondHalf.charAt(i) == 'o' ||
                    secondHalf.charAt(i) == 'u'){
                count2++;
            }
        }

        if(count1 == count2){
            return true;
        }
        return false;
    }
}
