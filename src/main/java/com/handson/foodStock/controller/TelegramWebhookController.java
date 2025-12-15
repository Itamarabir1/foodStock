//בדיקה צ'ט

package com.handson.foodStock.controller;

import com.handson.foodStock.service.TelegramService;
import com.handson.foodStock.telegram.Telegram;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/telegram")
public class TelegramWebhookController {

    private final TelegramService telegramService;
//    private final TelegramBot telegramBot;
    private final Telegram telegram;
    public TelegramWebhookController(TelegramService telegramService, Telegram telegram) {
        this.telegramService = telegramService;

        this.telegram = telegram;
    }

    @PostMapping
    public ResponseEntity<String> receiveFromTelegram(@RequestBody String updateJson) {
        try {
            System.out.println("Received update: " + updateJson);  // לוג מקורי ✅

            // ✅ הפונקציונליות המקורית נשארת
//            telegramService.handleUpdate(updateJson);
                telegram.handleUpdate(updateJson);
            // ✅ הפעלה של הבוט החדש
//            telegramBot.handleUpdate(updateJson);

            return ResponseEntity.ok("{\"status\":\"success\"}");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping
    public String test() {
        return "Telegram endpoint is alive!";
    }
}

