package org.ashish.learning.Java8;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class DurationDemo {

    static void main() {

        Instant start = Instant.now();
        Instant end = Instant.now();
        Duration d1 = Duration.between(start, end);
        System.out.println(d1);

        Duration d2 = Duration.of(1, ChronoUnit.MICROS);
        System.out.println(d2);
    }
}
