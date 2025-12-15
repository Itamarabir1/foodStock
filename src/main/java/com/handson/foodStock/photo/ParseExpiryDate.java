package com.handson.foodStock.photo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class ParseExpiryDate {



    public static LocalDate parseExpiryDate(String expiryString) {
        List<DateTimeFormatter> formatters = Arrays.asList(
                DateTimeFormatter.ofPattern("dd/MM/yyyy"),
                DateTimeFormatter.ofPattern("dd.MM.yyyy")
        );

        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(expiryString, formatter);
            } catch (DateTimeParseException e) {
                // ממשיכים לנסות את הפורמט הבא
            }
        }

        throw new IllegalArgumentException("Invalid expiry date format: " + expiryString);
    }
}
