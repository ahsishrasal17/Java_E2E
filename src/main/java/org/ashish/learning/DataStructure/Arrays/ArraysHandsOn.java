package org.ashish.learning.DataStructure.Arrays;

import java.util.Arrays;

public class ArraysHandsOn {

    static void main() {

        //Find element in array
        int[] arr = {1,12,55,54,76};
        int n = 55;
        for(int i : arr){
            if(i == n){
                System.out.println("Found");
            }
        }


        //Find max element
        int[] arr1 = {1,55,46,37,87,23,76,04};
        int max = Integer.MIN_VALUE;

        for(int i : arr1){
            if(i > max){
                max = i;
            }
        }
        System.out.println("Max Element is: " + max);



        //Sum of array
        int[] arr2 = {1,2,3,4,5};
        int sum = 0;
        for(int i : arr2){
            sum += i;
        }
        System.out.println("Array Sum is: " + sum);


        //Print Reverse Array
        int[] arr3 = {1,2,3,4,5};
        int left = 0;
        int right = arr.length - 1;

        System.out.println("Original Array is: " + Arrays.toString(arr3));
        while(left < right) {
            int temp = arr3[left];
            arr3[left] = arr3[right];
            arr3[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed Array is: " + Arrays.toString(arr3));
    }
}
