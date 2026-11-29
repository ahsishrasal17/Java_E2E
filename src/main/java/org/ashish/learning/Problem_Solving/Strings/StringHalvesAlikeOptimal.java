package org.ashish.learning.Problem_Solving.Strings;

public class StringHalvesAlikeOptimal {
    static void main() {
        String str = "book";
        boolean result = havlesAlike(str);
        System.out.println(result);
    }

    static boolean havlesAlike(String str){
        int half = str.length()/2;
        int vowelDifference = 0;

        for(int i=0; i<half; i++){
            if(isVowel(str.charAt(i))){
                vowelDifference++;
            }
            if(isVowel(str.charAt(i + half))){
                vowelDifference--;
            }
        }

        return vowelDifference == 0;
    }

    static boolean isVowel(char c){
        return switch (Character.toLowerCase(c)) {
            case 'a', 'e', 'i', 'o', 'u' -> true;
            default -> false;
        };
    }
}
