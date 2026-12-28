package org.ashish.learning.DSAPatterns;

public class LC202HappyNumber {
    static void main() {
        int n = 19;
        boolean result = isHappy(19);
        System.out.println("Is " + n + " a Happy Numbger: " + result);
    }

    static boolean isHappy(int n){
        int slow = n;
        int fast = getNext(n);

        while(fast != 1 && slow != fast){
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        }

        return fast == 1;

    }

    private static int getNext(int n){
        int totalSum = 0;
        while(n>0){
            int rem = n%10;
            totalSum += rem * rem;
            n /= 10;
        }
        return totalSum;
    }
}
