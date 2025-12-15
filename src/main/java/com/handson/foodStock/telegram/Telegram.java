package com.handson.foodStock.telegram;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class Telegram {

        private final TelegramProductFlowService flowService;
        private final TelegramFileHelper fileHelper;
        private final TelegramSenderService senderService;
        private TelegramConversationService conversationService;
        private final ObjectMapper mapper = new ObjectMapper();

        public Telegram(TelegramProductFlowService flowService,
                               TelegramFileHelper fileHelper,
                               TelegramSenderService senderService,
                        TelegramConversationService conversationService
                        ) {
            this.flowService = flowService;
            this.fileHelper = fileHelper;
            this.senderService = senderService;
            this.conversationService=conversationService;
        }

        /**
         * מקבל את ה־update מה־Telegram ומעביר ל־flowService לטיפול
         */
        public void handleUpdate(String updateJson) {
            try {
                System.out.println("📩 RAW UPDATE:");
                System.out.println(updateJson);

                JsonNode update = mapper.readTree(updateJson);
                JsonNode message = update.path("message");

                if (message.isMissingNode()) {
                    System.out.println("⚠️ אין message");
                    return;
                }

                conversationService.handleMessage(message);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /**
         * שולח הודעה ל־Telegram
         */
        public void sendMessage(String chatId, String text) {
            senderService.sendMessage(chatId, text);
        }

        /**
         * מחזיר את ה־file_path עבור file_id
         */
        public String getFilePath(String fileId) throws Exception {
            return fileHelper.getFilePath(fileId);
        }


}
