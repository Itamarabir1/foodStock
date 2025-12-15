package com.handson.foodStock.photo;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class ImageStorageService {

    private static final String SAVE_FOLDER = "C:\\Users\\user\\Downloads\\foodStock\\foodStock\\pictures";

    /**
     * שומר את התמונה מהמחשב לפי filePath שהתקבל מה-Telegram API
     * @param filePath הנתיב היחסי של התמונה ב-Telegram (file_path)
     * @return קובץ שנשמר במחשב
     * @throws IOException
     */
    public File downloadAndSave(String filePath) throws IOException {
        System.out.println("Downloading file");

        URL downloadUrl = new URL("https://api.telegram.org/file/bot8368373013:AAEq8ohCG0gURYFtctTgc2i9dPTnTCtsPRY/" + filePath);

        // שם קובץ ייחודי לפי זמן
        String newFileName = System.currentTimeMillis() + "_" + Paths.get(filePath).getFileName().toString();

        // יצירת תיקייה אם לא קיימת
        Files.createDirectories(Paths.get(SAVE_FOLDER));

        File targetFile = new File(SAVE_FOLDER, newFileName);

        // שמירה בפועל
        try (var in = downloadUrl.openStream()) {
            Files.copy(in, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }

        System.out.println("✅ File saved: " + targetFile.getAbsolutePath());
        return targetFile;
    }

}

