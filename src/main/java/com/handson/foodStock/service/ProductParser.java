package com.handson.foodStock.service;



import java.util.regex.Pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProductParser {

//    // Regex לחילוץ תאריכים (dd/MM/yyyy, dd.MM.yyyy, dd-MM-yyyy)
//    private final Pattern expiryPattern =
//            Pattern.compile("\\b(\\d{2}[./-]\\d{2}[./-]\\d{4})\\b");
//
//    /**
//     * מנקה טקסט מהתמונה: משאיר רק עברית, אנגלית, ספרות ותווים שימושיים
//     */
//    public String cleanText(String rawText) {
//        if (rawText == null) return "";
//        return rawText
//                .replaceAll("[^0-9./-אבגדהוזחטיכלמנסעפצקרשתA-Za-z\\s]", "")
//                .replaceAll("\\s{2,}", " ")
//                .trim();
//    }
//
//    /**
//     * חילוץ שם מוצר - מחזיר השורה הראשונה עם אותיות אחרי ניקוי
//     */
//    public String extractProductName(String text) {
//        if (text == null || text.isEmpty()) return null;
//
//        String[] lines = text.split("\n");
//        for (String line : lines) {
//            String cleanLine = cleanText(line);
//            // שורה עם יותר משני תווים אחרי ניקוי נחשבת לשם מוצר
//            if (cleanLine.length() > 2) {
//                return cleanLine;
//            }
//        }
//        return null;
//    }
//
//    /**
//     * חילוץ תאריך תפוגה - מחפש תבנית תאריך ומחזיר את הראשון שמצא
//     */
//    public String extractExpiry(String text) {
//        if (text == null || text.isEmpty()) return null;
//
//        Matcher matcher = expiryPattern.matcher(text);
//        if (matcher.find()) {
//            return matcher.group(1); // מחזיר את התאריך הראשון
//        }
//        return null;
//    }
}



