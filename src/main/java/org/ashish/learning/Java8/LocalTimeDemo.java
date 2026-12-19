package org.ashish.learning.Java8;

import java.sql.SQLOutput;
import java.time.LocalTime;

public class LocalTimeDemo {

    static void main() {

        LocalTime now = LocalTime.now();
        System.out.println("Current Time is: " + now);
        System.out.println("Current Hour is: " + now.getHour());
        System.out.println(("Current Minute is: " + now.getMinute()));
        LocalTime customTime = LocalTime.of(17,30,30);
        System.out.println("Custom Time is: " + customTime);
        System.out.println();

        String timeString = "15:30:45";
        LocalTime parsedTime = LocalTime.parse(timeString);
        System.out.println("Parsed TIme is: " + parsedTime);
        System.out.println("Past 1 Hour: " + now.minusHours(1));
        if(now.isAfter(now.plusHours(1))){
            System.out.println(true);
        } else System.out.println(false);
    }
}
