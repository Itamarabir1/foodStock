package com.handson.foodStock.service;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.CLAHE;
import org.opencv.imgproc.Imgproc;

import java.io.File;

public class OCRService {
}

//    //    private final ProductParser parser = new ProductParser();
//    private final Tesseract tesseract;
//
//
//    static {
//        // טוען את ה‑DLL של OpenCV
//        System.load("C:/Users/user/Downloads/opencv/build/java/x64/opencv_java490.dll");
//    }
//
//    public OCRService() {
//        tesseract = new Tesseract();
//        tesseract.setDatapath("C://Program Files//Tesseract-OCR/tessdata"); // תיקיית tessdata
//        tesseract.setLanguage("heb"); // עברית
//
//        // whitelist של ספרות + עברית
//        tesseract.setTessVariable("tessedit_char_whitelist", "0123456789./-אבגדהוזחטיכלמנסעפצקרשת ");
//        tesseract.setPageSegMode(6);
//    }
//}
//    /**
//     * קריאת טקסט מהתמונה
//     */
////    public String extractText(File imageFile) {
////
////        if (imageFile == null || !imageFile.exists() || imageFile.length() == 0) {
////            throw new RuntimeException(
////                    "Original image file invalid or empty: " +
////                            (imageFile != null ? imageFile.getAbsolutePath() : "null")
////            );
////        }
////
////        try {
////            File processedFile = preprocessImage(imageFile);
////            // OCR
////            String rawText = tesseract.doOCR(processedFile);
////
////            // ✅ סינון רעש בסיסי
////            String cleanedText = rawText
////                    .replaceAll("[^0-9./-אבגדהוזחטיכלמנסעפצקר]", "")
////                    .replaceAll("\\s{2,}", " ")
////                    .trim();
////
////            // ✅ קריאה ל־Parser מכאן
////            String productName = parser.extractProductName(cleanedText);
////            String expiryDate = parser.extractExpiry(cleanedText);
////
////            // ✅ הדפסה מסודרת וברורה
////            System.out.println("\n-----------------------------");
////            System.out.println("File: " + imageFile.getName());
////            System.out.println("Cleaned OCR Text:\n" );
////            System.out.println("Detected Product: " + (productName != null ? productName : "Not found"));
////            System.out.println("Detected Expiry: " + (expiryDate != null ? expiryDate : "Not found"));
////            System.out.println("-----------------------------\n");
////
////            // ✅ מחזירים תוצאה מאורגנת (ל־Controller)
////            return "Product: " + (productName != null ? productName : "Not found") +
////                    "\nExpiry: " + (expiryDate != null ? expiryDate : "Not found");
////
////        } catch (TesseractException e) {
////            throw new RuntimeException("OCR failed for file: " + imageFile.getName(), e);
////        }
////    }
////
////
////    /**
////     * Preprocessing בסיסי עם OpenCV
////     */
////    private File preprocessImage(File imageFile) {
////        Mat img = Imgcodecs.imread(imageFile.getAbsolutePath());
////
////        if (img.empty()) {
////            throw new RuntimeException(
////                    "OpenCV failed to read image: " + imageFile.getAbsolutePath()
////            );
////        }
////        // קריאת התמונה המקורית
////
////// המרה לגווני אפור לפני CLAHE
////        Mat imgGray = new Mat();
////        Imgproc.cvtColor(img, imgGray, Imgproc.COLOR_BGR2GRAY);
////        Imgcodecs.imwrite("debug_step1_gray_" + imageFile.getName(), imgGray);
////
////// עכשיו מריצים CLAHE
////        Mat claheImg = new Mat();
////        CLAHE clahe = Imgproc.createCLAHE();
////        clahe.setClipLimit(2.0);
////        clahe.apply(imgGray, claheImg);
////        Imgcodecs.imwrite("debug_step2_clahe_" + imageFile.getName(), claheImg);
////
////        // Resize
////        Mat resizedImg = new Mat();
////        Imgproc.resize(claheImg, resizedImg, new Size(claheImg.width() * 4, claheImg.height() * 2));
////        Imgcodecs.imwrite("debug_step3_resize_" + imageFile.getName(), resizedImg);
////
////// Adaptive Threshold
//////        Mat threshImg = new Mat();
//////        Imgproc.adaptiveThreshold(resizedImg, threshImg, 255,
//////                Imgproc.ADAPTIVE_THRESH_GAUSSIAN_C,
//////                Imgproc.THRESH_BINARY, 11, 2);
//////        Imgcodecs.imwrite("debug_step4_thresh_" + imageFile.getName(), threshImg);
//////
//////// Morphology
//////        Mat morphImg = new Mat();
//////        Mat kernel = Imgproc.getStructuringElement(Imgproc.MORPH_RECT, new Size(2, 2));
//////        Imgproc.morphologyEx(threshImg, morphImg, Imgproc.MORPH_CLOSE, kernel);
//////        Imgcodecs.imwrite("debug_step5_morph_" + imageFile.getName(), morphImg);
////
////// שמירה כקובץ זמני
////        File tempFile = new File("temp.png"+ imageFile.getName());
////        Imgcodecs.imwrite(tempFile.getAbsolutePath(), resizedImg);
////
////
////        return tempFile;
////
////
////    }
//////    string spring= "פורה\n" +
//////            "חייב בפיקדון 30 אג'\n" +
//////            "יוחננוף\n" +
//////            "6.60\n" +
//////            "ספרינג\n" +
//////            "15.07. 26 PAT\n" +
//////            "115\n" +
//////            "ea\n" +
//////            "ללא\n" +
//////            "חומרים\n" +
//////            "משמרים\n" +
//////            "משקה תה קר\n" +
//////            "15";
//////    String ss="מיני קרקר עגול\n" +
//////        "30 11 2026\n" +
//////        "L51335C 05:07";
//    }
