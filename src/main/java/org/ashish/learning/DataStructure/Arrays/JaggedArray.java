package org.ashish.learning.DataStructure.Arrays;

public class JaggedArray {

    static void main() {

        char[][] jagged = new char[3][];
        jagged[0] = new char[]{'a'};
        jagged[1] = new char[]{'b','c','d'};
        jagged[2] = new char[]{'e'};

        for(int i=0; i<jagged.length; i++){
            for(int j=0; j<jagged[i].length; j++){
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
}
