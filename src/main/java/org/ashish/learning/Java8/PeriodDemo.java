package org.ashish.learning.Java8;

import java.time.LocalDate;
import java.time.Period;

public class PeriodDemo {

    static void main() {

        LocalDate now = LocalDate.now();
        LocalDate then = LocalDate.of(1997, 8, 1);
        Period between = Period.between(now, then);
        System.out.println(between);

    }
}
