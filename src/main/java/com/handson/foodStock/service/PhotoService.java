package com.handson.foodStock.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class PhotoService {

//    @Value("${telegram.bot.token}")
//    private String botToken;
//
//    private static final String SAVE_FOLDER = "C:\\Users\\user\\Downloads\\foodStock\\foodStock\\pictures";
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public File downloadAndSave(String fileId) throws Exception {
//        System.out.println("down");
//        URL getFileUrl = new URL("https://api.telegram.org/bot" + botToken + "/getFile?file_id=" + fileId);
//        InputStream getFileStream = getFileUrl.openStream();
//        JsonNode json = mapper.readTree(getFileStream);
//        String filePath = json.get("result").get("file_path").asText();
//
//        URL downloadUrl = new URL("https://api.telegram.org/file/bot" + botToken + "/" + filePath);
//        String newFileName = System.currentTimeMillis() + "_" + Paths.get(filePath).getFileName();
//
//        Files.createDirectories(Paths.get(SAVE_FOLDER));
//        File targetFile = new File(SAVE_FOLDER, newFileName);
//
//        try (InputStream in = downloadUrl.openStream()) {
//            Files.copy(in, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
//        }
//
//        System.out.println("✅ File saved: " + targetFile.getAbsolutePath());
//        return targetFile;
//    }
}

