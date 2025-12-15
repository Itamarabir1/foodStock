package com.handson.foodStock.telegram;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

@Service
public class TelegramFileHelper {

    @Value("${telegram.bot.token}")
    private String botToken;

    private final ObjectMapper mapper = new ObjectMapper();

    // מקבל file_id ומחזיר את file_path
    public String getFilePath(String fileId) throws Exception {
        URL getFileUrl = new URL("https://api.telegram.org/bot" + botToken + "/getFile?file_id=" + fileId);
        try (InputStream is = getFileUrl.openStream()) {
            JsonNode json = mapper.readTree(is);
            return json.get("result").get("file_path").asText();
        }
    }
    public InputStream downloadFileAsStream(String filePath) throws IOException {
        URL url = new URL("https://api.telegram.org/file/bot" + botToken + "/" + filePath);
        return url.openStream();
    }
    public InputStream downloadTelegramFileAsStream(String fileId) throws IOException {
        // מקבל את file_path
        URL getFileUrl = new URL("https://api.telegram.org/bot" + botToken + "/getFile?file_id=" + fileId);
        JsonNode json;
        try (InputStream is = getFileUrl.openStream()) {
            json = mapper.readTree(is);
        }
        String filePath = json.get("result").get("file_path").asText();

        // מחזיר InputStream של הקובץ
        URL downloadUrl = new URL("https://api.telegram.org/file/bot" + botToken + "/" + filePath);
        return downloadUrl.openStream();
    }

}
