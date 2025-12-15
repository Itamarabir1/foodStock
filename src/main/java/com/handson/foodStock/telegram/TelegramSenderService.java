package com.handson.foodStock.telegram;

import com.handson.foodStock.model.ProductService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
@Service
public class TelegramSenderService {
   private final ProductService productService;

    public TelegramSenderService(ProductService productService) {
        this.productService = productService;
    }

    private final String token = "8368373013:AAEq8ohCG0gURYFtctTgc2i9dPTnTCtsPRY";

    public void sendMessage(String chatId, String text) {
        try {
            String urlString = "https://api.telegram.org/bot" + token + "/sendMessage";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");

            String input = "{\"chat_id\":\"" + chatId + "\",\"text\":\"" + text + "\"}";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(input.getBytes());
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            System.out.println("sendMessage response code: " + responseCode);

            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Scheduled(cron = "0 0 9 * * ?") // כל יום בשעה 9 בבוקר
    public void notifyExpiredProducts() {
        System.out.println("notifyExpiredProducts");
        var expiredProducts = productService.getExpiredProducts();
        if (expiredProducts.isEmpty()) {
            System.out.println("אין מוצרים שפגו");
            return;
        }// מחזיר רשימת מוצרים שפגו
        for (var product : expiredProducts) {
            String message = "המוצר " + product.getName() + " פג תוקף בתאריך " + product.getExpiryDate();
            sendMessage("174974839", message);
        }
    }


}
