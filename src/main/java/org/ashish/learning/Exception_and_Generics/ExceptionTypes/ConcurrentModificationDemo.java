package org.ashish.learning.Exception_and_Generics.ExceptionTypes;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

public class ConcurrentModificationDemo {

    static void main() {

        List<Integer> arr = new ArrayList<>(List.of(10,20,30,40));
        for(int i : arr){
            try
            {
                if (i == 20)
                {
                    arr.remove(Integer.valueOf(i));
                }
            }catch (ConcurrentModificationException e){
                System.out.println("Concurrent Modification " + e);
            }
        }

    }
}
