package org.ashish.learning.DataStructure.Arrays;

public class TwoDimensionalArray {

    static void main() {

        int[][] arr = new int[2][3];
        arr[0][0] = 10;
        arr[0][1] = 11;
        arr[0][2] = 12;
        arr[1][0] = 20;
        arr[1][1] = 21;
        arr[1][2] = 22;

        System.out.println(arr[0][1]);
        System.out.println(arr[1][2]);


        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix.length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        char[][] arr1 = new char[3][2];
        arr1[0][0] = 'a';
        arr1[0][1] =  'b';
        arr1[1][0] = 'c';
        arr1[1][1] = 'd';
        arr1[2][0] = 'e';
        arr1[2][1] = 'f';

        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr1[i].length; j++){
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }
    }
}
