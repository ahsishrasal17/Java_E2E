package org.ashish.learning.DataStructure.Arrays;

public class ArrayDemo {

    static void main() {

        int[] arr = new int[10];
        System.out.println(arr[0]);
        arr[3] =67;
        arr[6] = 70;

        for(int i=0; i< arr.length; i++){
            System.out.println(arr[i]);
        }

        int[] arr1 = {1,2,3,4,5};
        for(int i  : arr1){
            System.out.println(i);
        }
    }
}
