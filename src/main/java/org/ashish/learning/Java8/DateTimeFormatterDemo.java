package org.ashish.learning.Java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterDemo {

    static void main() {

        String date = "01/08/1997";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate foramttedDate = LocalDate.parse(date, dateTimeFormatter);
        System.out.println(("Formatted Date is: " + foramttedDate));


        String dateTime = "2023-04-24 14:24:50+5:30";
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ssXXX");
        ZonedDateTime formattedDateTime = ZonedDateTime.parse(dateTime, dateTimeFormatter1);
        System.out.println(formattedDateTime);

    }
}
