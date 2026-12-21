package org.ashish.learning.Java8;

import java.time.LocalDate;

public class LocalDateDemo {

    static void main() {
        LocalDate now = LocalDate.now();
        System.out.println("Today's Date is: " + now);
        LocalDate customDate = LocalDate.of(1997, 8,1);
        System.out.println("Month is: " + now.getMonth());
        System.out.println("Day of Month is: " + now.getDayOfMonth());
        System.out.println("Day of Week is: " + now.getDayOfWeek());
        System.out.println("Day of Year is: " + now.getDayOfYear());
        System.out.println();

        System.out.println("Yesterday: " + now.minusDays(1));
        System.out.println("3 months Ago: " + now.minusMonths(3));
        System.out.println();

        if(now.isLeapYear()){
            System.out.println("Leaf Year");
        }else System.out.println("Non Leaf Year");

    }
}
