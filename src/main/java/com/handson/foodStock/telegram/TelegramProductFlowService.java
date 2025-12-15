package com.handson.foodStock.telegram;

import com.handson.foodStock.model.Product;
import com.handson.foodStock.photo.*;
import com.handson.foodStock.model.ProductService;
import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class TelegramProductFlowService {

        private final ImageStorageService imageStorageService;
        private final ProductService productService;
        private final TelegramSenderService senderService;
        private final TelegramFileHelper telegramFileHelper;
        private final OCR ocrService;
        private final DateExtractor dateExtractor;
        private final S3StorageService s3StorageService;

        private final Map<String, Integer> userState = new HashMap<>();
        private final Map<String, String> nameMap = new HashMap<>();
        private final Map<String, Integer> quantityMap = new HashMap<>();

        public TelegramProductFlowService(ImageStorageService imageStorageService,
                                          ProductService productService,
                                          TelegramSenderService senderService,
                                          TelegramFileHelper telegramFileHelper,
                                          OCR ocrService,
                                          DateExtractor dateExtractor,
                                          S3StorageService s3StorageService) {
            this.imageStorageService = imageStorageService;
            this.productService = productService;
            this.senderService = senderService;
            this.telegramFileHelper=telegramFileHelper;
            this.ocrService = ocrService;
            this.dateExtractor = dateExtractor;
            this.s3StorageService = s3StorageService;

        }


    public FlowResponse handleText(String chatId, String text) {
        int state = userState.getOrDefault(chatId, 0);

        switch (state) {

            // שלב 0 – בקשת שם מוצר
            case 0:
                userState.put(chatId, 1);
                return new FlowResponse("שלום! 🛒 איזה מוצר אתה רוצה להעלות? (שם בלבד)", false);

            // שלב 1 – קבלת שם מוצר
            case 1:

                // אם המשתמש שלח מספר במקום שם
                if (text.matches("\\d+")) {
                    return new FlowResponse("❌ נראה שהכנסת מספר. אנא הקלד *שם של מוצר*.", false);
                }

                // אם שלח טקסט תקין
                nameMap.put(chatId, text);
                userState.put(chatId, 2);
                return new FlowResponse("✅ נרשם! עכשיו הכנס כמות.", false);

            // שלב 2 – קבלת כמות
            case 2:
                try {
                    int quantity = Integer.parseInt(text);

                    if (quantity <= 0) {
                        return new FlowResponse("❌ הכמות חייבת להיות מספר גדול מ־0.", false);
                    }

                    quantityMap.put(chatId, quantity);
                    userState.put(chatId, 3);
                    return new FlowResponse("✅ מצוין! עכשיו שלח לי *תמונה של המוצר* 📸", false);

                } catch (NumberFormatException e) {
                    return new FlowResponse("❌ הכנס *מספר בלבד* עבור הכמות.", false);
                }

                // שלב 3 – קבלת תמונה
            case 3:
                return new FlowResponse(
                        "❌ אני מחכה לתמונה 📸\nאנא שלח *תמונה של המוצר בלבד*.",
                        false
                );

                // כאן תטפל בתמונה

            default:
                userState.put(chatId, 0);
                return new FlowResponse("⚠️ התרחשה שגיאה. בוא נתחיל מחדש. מה שם המוצר?", false);
        }
    }


    public FlowResponse handlePhoto(String chatId, String fileID) throws IOException {
        // ✅ בדיקה שהמשתמש באמת בשלב של תמונה
        int state = userState.getOrDefault(chatId, 0);

        if (state != 3) {
            return new FlowResponse(
                    "❌ לא ציפיתי לתמונה כרגע.\nאנא עקוב אחרי השלבים.",
                    false
            );
        }
        try {
            System.out.println("handlePhoto");
        // 1️⃣ הורדת התמונה מה-Telegram כ-InputStream
        InputStream imageStream = telegramFileHelper.downloadTelegramFileAsStream(fileID);
        // 2️⃣ קריאת כל הבייטים לזיכרון (נדרש גם ל-OCR וגם ל-S3)
        byte[] imageBytes = imageStream.readAllBytes();
        // 3️⃣ OCR ישירות מה-byte[]
        String ocrText = ocrService.scanImage(new ByteArrayInputStream(imageBytes));
        String expired = dateExtractor.extractDate(ocrText);

        LocalDate expiredDate= ParseExpiryDate.parseExpiryDate(expired);
        System.out.println("expired!! " + expiredDate.toString());

            // 4️⃣ יצירת קובץ זמני כדי להתאים ל-createProduct (File)
            File tempFile = File.createTempFile("product_", ".jpg");
            try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                fos.write(imageBytes);
            }

            // 5️⃣ יצירת שם קובץ קריא ל-S3
            String productName = nameMap.get(chatId); // שם שהמשתמש נתן
            if (productName == null || productName.isBlank()) {
                productName = "product";
            }
            String safeName = productName.toLowerCase().replaceAll("[^a-zA-Z0-9א-ת]", "_");
            String fileName = safeName + "_" + System.currentTimeMillis() + ".jpg";
            String s3Key = "apps/itamar/" + fileName;

            // 6️⃣ העלאה ל-S3
            String key= s3StorageService.uploadFile(s3Key, new ByteArrayInputStream(imageBytes), imageBytes.length);
                System.out.println("chatID!!!!!"+chatId);
            // 7️⃣ יצירת המוצר במסד עם File זמני
            createProduct(chatId, tempFile, expiredDate, key);

            // 8️⃣ מחיקת הקובץ הזמני בסיום
            tempFile.deleteOnExit();


//            String filePath = telegramFileHelper.getFilePath(fileID);
//
//            InputStream imageStream = telegramFileHelper.downloadFileAsStream(filePath);
//

//            String s3Key = "apps/itamarabir/" + nameMap.get(chatId) + ".jpg";
//
//
//            // 4. העלאה ל-S3
//            s3StorageService.uploadFile(s3Key,imageStream, imageStream.available());
//
//            System.out.println("✅ Uploaded to S3: " + s3Key);
//
//
//            File imageFile = imageStorageService.downloadAndSave(filePath);
//            String scan= ocrService.scanImage(imageFile);
//            String expired= dateExtractor.extractDate(scan);
//            System.out.println("expired!!"+expired);
//
//
//            createProduct(chatId, imageFile, expired);
            return new FlowResponse("✅ המוצר נשמר בהצלחה! ,התוקף הוא:"+expiredDate.toString(), true);
        } catch (Exception e) {
            e.printStackTrace();
            return new FlowResponse("❌ קרתה שגיאה בשמירת התמונה. לא זוהה תאריך, נסה שוב", false);
        }
    }


    private void createProduct(String chatId,File imageFile,LocalDate expiredDate, String key) {
    System.out.println("createProduct");
        String name = nameMap.get(chatId);
        Integer quantity = quantityMap.get(chatId);

        // יצירת מוצר עם ID
        Product product = new Product();
        product.setId(UUID.randomUUID().toString());
        product.setName(name);
        product.setQuantity(quantity);
        product.setImagePath(imageFile.getAbsolutePath());
        product.setExpirationDate(expiredDate);
        product.setImageKey(key);
        // שמירה במונגו
        Product savedProduct = productService.save(product);
        System.out.println(savedProduct.toString()); // ID שנוצר במסד


        // הדפסה מסודרת
        System.out.println("🎉 מוצר נשמר בהצלחה:");
        System.out.println("ID: " + product.getId());
        System.out.println("שם מוצר: " + product.getName());
        System.out.println("כמות: " + product.getQuantity());
        System.out.println("נתיב תמונה: " + product.getImagePath());
        System.out.println( "תאריך" +product.getExpiryDate());

        // ניקוי מצב המשתמש
        userState.remove(chatId);
        nameMap.remove(chatId);
        quantityMap.remove(chatId);
    }

}