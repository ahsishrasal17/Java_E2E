package org.ashish.learning.Exception_and_Generics.Exception;

import java.util.Scanner;

public class TryWithResourceDemo {

    public void tryWithResource(){
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter a number: ");
            int num = sc.nextInt();
            System.out.println("You Entered: " + num);
        }catch (Exception e){
            System.out.println("Error " + e);
        }
        System.out.println("Scanner Closed Automatically");
    }

    static void main() {

        TryWithResourceDemo obj = new TryWithResourceDemo();
        obj.tryWithResource();
    }
}
