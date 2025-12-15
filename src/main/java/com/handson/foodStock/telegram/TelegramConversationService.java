package com.handson.foodStock.telegram;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class TelegramConversationService {

    private final TelegramProductFlowService flowService;
    private final TelegramSenderService senderService;

    public TelegramConversationService(TelegramProductFlowService flowService,
                                       TelegramSenderService senderService) {
        this.flowService = flowService;
        this.senderService = senderService;
    }

    public void handleMessage(JsonNode message) throws IOException {
        String chatId = message.path("chat").path("id").asText();

        if (message.has("text")) {
            FlowResponse response = flowService.handleText(chatId, message.get("text").asText());
            senderService.sendMessage(chatId, response.getMessageToUser());
        }

        if (message.has("photo")) {
            String fileId = message.get("photo")
                    .get(message.get("photo").size() - 1)
                    .path("file_id")
                    .asText();

            FlowResponse response = flowService.handlePhoto(chatId, fileId);
            senderService.sendMessage(chatId, response.getMessageToUser());
        }
    }

}