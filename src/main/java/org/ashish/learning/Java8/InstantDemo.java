package org.ashish.learning.Java8;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class InstantDemo {

    static void main() {

        long currentMillis = System.currentTimeMillis();
        System.out.println("Milli Seconds till now from 1970 UTC: " + currentMillis);
        System.out.println();

        Instant now = Instant.now();
        System.out.println("Current Instant in nanoSeconds UTC: " + now);

        ZonedDateTime currentInstantAsia = now.atZone(ZoneId.of("Asia/Calcutta"));
        System.out.println("Current Instant Asia: " + currentInstantAsia);
    }
}
