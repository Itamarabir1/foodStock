package com.handson.foodStock.service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class GoogleOCRServiceHTTP {

//    private static final String API_KEY = "AIzaSyBtNNXSC0xU9FDAqfmti7FtlU_5cax1p3Y";
//
//    public String detectText(File imageFile) throws IOException {
//        System.out.println(imageFile.getName()+ ": ");
//        // קרא את קובץ התמונה לבייטים
//        byte[] imageBytes = readFileToBytes(imageFile);
//        String base64Image = Base64.getEncoder().encodeToString(imageBytes);
//
//        // JSON לבקשת API
//        String jsonRequest = "{\n" +
//                "  \"requests\": [\n" +
//                "    {\n" +
//                "      \"image\": {\n" +
//                "        \"content\": \"" + base64Image + "\"\n" +
//                "      },\n" +
//                "      \"features\": [\n" +
//                "        {\"type\": \"DOCUMENT_TEXT_DETECTION\"}\n" +
//                "      ]\n" +
//                "    }\n" +
//                "  ]\n" +
//                "}";
//
//        // URL של ה-Vision API עם API Key
//        URL url = new URL("https://vision.googleapis.com/v1/images:annotate?key=" + API_KEY);
//        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//        conn.setDoOutput(true);
//        conn.setRequestMethod("POST");
//        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
//
//        // שלח את ה-JSON
//        try (OutputStream os = conn.getOutputStream()) {
//            os.write(jsonRequest.getBytes("UTF-8"));
//        }
//
//        // קבל את התגובה
//        int responseCode = conn.getResponseCode();
//        InputStream is = (responseCode == 200) ? conn.getInputStream() : conn.getErrorStream();
//        String response = new String(is.readAllBytes(), "UTF-8");
//
//        // ניתוח JSON עם Jackson
//        // קריאה ראשונה ל-JSON
//        ObjectMapper mapper = new ObjectMapper();
//        JsonNode root = mapper.readTree(response);
//
//// קבל את הטקסט המלא
//        JsonNode fullTextNode = root.at("/responses/0/fullTextAnnotation/text");
//        String resultText = fullTextNode.asText("");
//
//// אם ריק, fallback ל-textAnnotations
//        if(resultText.isEmpty()) {
//            JsonNode textAnnotations = root.at("/responses/0/textAnnotations");
//            if (textAnnotations.isArray() && textAnnotations.size() > 0) {
//                // כאן בחר את המילה/שורה הנכונה לפי גודל bounding box או קריטריון אחר
//                StringBuilder sb = new StringBuilder();
//                for (JsonNode annotation : textAnnotations) {
//                    sb.append(annotation.get("description").asText()).append(" ");
//                }
//                resultText = sb.toString().trim();
//            }
//        }
//
//// הדפסה
//        System.out.println("\n==============================");
//
//        System.out.println("==============================\n");
//
//
//
////        String productName = ProductNameExtractor.extractProductName(root);
//        System.out.println("********************");
////        System.out.println("Detected product name: " + productName+ "/" );  // רק השם
//
//        System.out.println("********************");
//
////        String extractedDate = DateExtractor.extractDate(resultText);
////        System.out.println("Detected date: " + extractedDate);        // התאריך
//
//        return resultText;
//    }
//
//    private byte[] readFileToBytes(File file) throws IOException {
//        try (FileInputStream fis = new FileInputStream(file)) {
//            return fis.readAllBytes();
//        }
//    }

}