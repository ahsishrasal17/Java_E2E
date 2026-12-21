package org.ashish.learning.Problem_Solving.Arrays;

public class CountIntegersWithEvenDigitSum {
    static void main() {
        int num = 30;
        int count = sum(num);
        System.out.println(count);
    }

    static int sum(int num){
        int count = 0;
        for(int i=1; i<=num; i++){
            int value = i;
            int result = 0;
            while(value > 0){
                int remainder = value%10;
                result = result + remainder;
                value = value/2;
            }
            if(result % 2 == 0){
                count++;
            }
        }
        return count;
    }
}
