package org.ashish.learning.Java8;

import java.time.LocalDateTime;

public class LocalDateTimeDemo {

    static void main() {

        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current DateTime is: " + now);
        LocalDateTime customeDateTime = LocalDateTime.of(1997,8,1,17,5,30,678);
        System.out.println("Custom DateTimeis: " + customeDateTime);
        LocalDateTime parsedDateTime = LocalDateTime.parse("2026-01-01T13:48");
        System.out.println("Parsed DateTime is " + parsedDateTime   );
    }
}
