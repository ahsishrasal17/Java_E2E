package org.ashish.learning.DataStructure.Arrays;

import java.util.Arrays;

public class ArraysSort {

    static void main() {
        int[] arr = {3,4,8,1,0};
        Arrays.sort(arr);
        System.out.println("Assending Array with primitive values");
        for(int i  :arr){
            System.out.print(i + " ");
        }
        System.out.println();

        Integer[] arr1 = {3,4,8,1,0};
        Arrays.sort(arr1, (a,b) -> b - a);
        System.out.println("Descending Array with Wrapper Class (can use Comparator)");
        for(int i : arr1){
            System.out.print(i + " ");
        }
    }
}
