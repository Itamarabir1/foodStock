package com.handson.foodStock.photo;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
@Service
public class OCR {

        private static final String API_KEY = "AIzaSyBtNNXSC0xU9FDAqfmti7FtlU_5cax1p3Y";
        private final ObjectMapper mapper = new ObjectMapper();

        /**
         * סורק את הקובץ ומחזיר את הטקסט שהתקבל
         */
        public String scanImage(File imageFile) throws IOException {
            System.out.println("scan");
            byte[] imageBytes = readFileToBytes(imageFile);
            String base64Image = Base64.getEncoder().encodeToString(imageBytes);

            String jsonRequest = "{\n" +
                    "  \"requests\": [\n" +
                    "    {\n" +
                    "      \"image\": {\"content\": \"" + base64Image + "\"},\n" +
                    "      \"features\": [{\"type\": \"DOCUMENT_TEXT_DETECTION\"}]\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";

            URL url = new URL("https://vision.googleapis.com/v1/images:annotate?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonRequest.getBytes("UTF-8"));
            }

            int responseCode = conn.getResponseCode();
            InputStream is = (responseCode == 200) ? conn.getInputStream() : conn.getErrorStream();
            String response = new String(is.readAllBytes(), "UTF-8");

            // ניתוח JSON
            JsonNode root = mapper.readTree(response);
            JsonNode fullTextNode = root.at("/responses/0/fullTextAnnotation/text");
            String resultText = fullTextNode.asText("");

            // fallback ל-textAnnotations אם צריך
            if (resultText.isEmpty()) {
                JsonNode textAnnotations = root.at("/responses/0/textAnnotations");
                if (textAnnotations.isArray() && textAnnotations.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (JsonNode annotation : textAnnotations) {
                        sb.append(annotation.get("description").asText()).append(" ");
                    }
                    resultText = sb.toString().trim();
                }
            }

            System.out.println("📄 OCR Text: " + resultText);
            return resultText;
        }

        /**
         * סורק את הקובץ ומחזיר את התאריך המופק מתוך הטקסט
         */
        public String scanAndExtractDate(File imageFile) throws IOException {
            String ocrText = scanImage(imageFile);
            System.out.println(":תוקף תאריך: "  + ocrText);
            return DateExtractor.extractDate(ocrText);
        }

        private byte[] readFileToBytes(File file) throws IOException {
            try (FileInputStream fis = new FileInputStream(file)) {
                return fis.readAllBytes();
            }
        }
    public String scanImage(InputStream inputStream) throws IOException {
        System.out.println("scan new");

        byte[] imageBytes = inputStream.readAllBytes();
        String base64Image = Base64.getEncoder().encodeToString(imageBytes);

        String jsonRequest = "{\n" +
                "  \"requests\": [\n" +
                "    {\n" +
                "      \"image\": {\"content\": \"" + base64Image + "\"},\n" +
                "      \"features\": [{\"type\": \"DOCUMENT_TEXT_DETECTION\"}]\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        URL url = new URL("https://vision.googleapis.com/v1/images:annotate?key=" + API_KEY);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonRequest.getBytes(StandardCharsets.UTF_8));
        }

        InputStream is = (conn.getResponseCode() == 200) ? conn.getInputStream() : conn.getErrorStream();
        String response = new String(is.readAllBytes(), StandardCharsets.UTF_8);

        JsonNode root = mapper.readTree(response);
        JsonNode fullTextNode = root.at("/responses/0/fullTextAnnotation/text");
        String resultText = fullTextNode.asText("");

        if (resultText.isEmpty()) {
            JsonNode textAnnotations = root.at("/responses/0/textAnnotations");
            if (textAnnotations.isArray() && textAnnotations.size() > 0) {
                StringBuilder sb = new StringBuilder();
                for (JsonNode annotation : textAnnotations) {
                    sb.append(annotation.get("description").asText()).append(" ");
                }
                resultText = sb.toString().trim();
            }
        }

        System.out.println("📄 OCR Text: " + resultText);
        return resultText;
    }

}

