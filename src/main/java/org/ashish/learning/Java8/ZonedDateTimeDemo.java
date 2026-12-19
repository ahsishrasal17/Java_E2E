package org.ashish.learning.Java8;

import java.awt.desktop.SystemEventListener;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class ZonedDateTimeDemo {

    static void main() {

        ZonedDateTime now = ZonedDateTime.now();
        System.out.println("Current Local DateTime is: " + now);
        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println("Total Zones Are: " + availableZoneIds.size());
        //availableZoneIds.forEach(System.out::println);
        System.out.println();

        ZonedDateTime customZonedDateTime = ZonedDateTime.of(2026, 01, 01, 15, 30, 30, 564, ZoneId.of("Africa/Nairobi"));
        System.out.println(customZonedDateTime);
        System.out.println("Custom DateTime Is: " + customZonedDateTime);
        System.out.println();

        ZonedDateTime asiaDateTime = ZonedDateTime.now(ZoneId.of("Asia/Calcutta"));
        System.out.println("Current Asia DateTime is: " + asiaDateTime);
        ZonedDateTime newYorkDateTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("Current New York DateTime is: " + newYorkDateTime);
        System.out.println();

        ZonedDateTime parsedDateTime = ZonedDateTime.parse("2026-12-19T01:40:42.447022100-05:00[America/New_York]");
    }
}
