//בדיקה
package com.handson.foodStock.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.handson.foodStock.model.ProductService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class TelegramService {
//    @Value("${telegram.bot.token}")
//    private String botToken;
//    private final ObjectMapper mapper = new ObjectMapper();
//    private final PhotoService photoService;
//    private final ProductService productService;
//
//    public TelegramService(PhotoService photoService, ProductService productService) {
//
//        this.photoService = photoService;
//        this.productService = productService;
//
//    }
//
//    public void handleUpdate(String updateJson) throws JsonProcessingException {
//        JsonNode update = mapper.readTree(updateJson);
//
//        if (update.has("message") && update.get("message").has("chat")) {
//            if (update.get("message").has("text")) {
//                String text = update.get("message").get("text").asText();
//                System.out.println("Text: " + text);
//            }
//
//            if (update.get("message").has("photo")) {
//                JsonNode photos = update.get("message").get("photo");
//                String fileId = photos.get(photos.size() - 1).get("file_id").asText();
//
//                try {
//                    // הורדה ושמירה של הקובץ
//                    File savedFile = photoService.downloadAndSave(fileId);
//
//                    // יצירת מוצר ושמירה למונגו
//                    productService.createProductFromPhoto(savedFile);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//
//        }
}

