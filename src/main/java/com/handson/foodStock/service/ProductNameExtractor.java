package com.handson.foodStock.service;

import com.fasterxml.jackson.databind.JsonNode;

public class ProductNameExtractor {

//    public static String extractProductName(JsonNode root) {
//        JsonNode textAnnotations = root.at("/responses/0/textAnnotations");
//
//        // חייב להיות לפחות 2 כי איבר 0 הוא כל הטקסט המלא
//        if (!textAnnotations.isArray() || textAnnotations.size() < 2) {
//            return "";
//        }
//
//        int minY = Integer.MAX_VALUE;
//        String topWord = "";
//
//        // מתחילים מ־1 כדי לדלג על כל הטקסט המלא
//        for (int i = 1; i < textAnnotations.size(); i++) {
//            JsonNode annotation = textAnnotations.get(i);
//            JsonNode vertices = annotation.at("/boundingPoly/vertices");
//
//            if (vertices.isArray() && vertices.size() == 4) {
//                int y = vertices.get(0).get("y").asInt();
//                String word = annotation.get("description").asText().trim();
//
//                // סינון: לא מספרים, לא ריקים, לא קצרים מדי
//                if (word.isEmpty() || word.matches("\\d+") || word.length() <= 2) {
//                    continue;
//                }
//
//                if (y < minY) {
//                    minY = y;
//                    topWord = word;
//                }
//            }
//        }
//
//        return topWord;
//    }

}

