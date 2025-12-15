package com.handson.foodStock.photo;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDate;
@Service
public class DateExtractor {

    public static String extractDate(String text) {
        // תבנית שמזהה תאריכים עם יום, חודש ושנה (שנה אופציונלית)
        Pattern datePattern = Pattern.compile("\\b(\\d{1,2})[\\.\\-/](\\d{1,2})(?:[\\.\\-/](\\d{2,4}))?\\b");
        Matcher matcher = datePattern.matcher(text);

        while (matcher.find()) {
            int day = Integer.parseInt(matcher.group(1));
            int month = Integer.parseInt(matcher.group(2));
            String year = matcher.group(3); // השנה אופציונלית

            // בדיקה בסיסית לתוקף יום/חודש
            if (day >= 1 && day <= 31 && month >= 1 && month <= 12) {
                if (year == null || year.isEmpty()) {
                    year = String.valueOf(LocalDate.now().getYear()); // אם אין שנה, משתמשים בשנה הנוכחית
                } else if (year.length() == 2) {
                    year = "20" + year; // אם שנתיים, משלימים ל-20xx
                }
                // מחזיר בפורמט dd.MM.yyyy
                return String.format("%02d.%02d.%s", day, month, year);
            }
        }

        // אם לא נמצא תאריך תקין, מחזירים הודעת שגיאה
        return null;
    }


}

