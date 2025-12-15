package com.handson.foodStock.service;

import com.handson.foodStock.photo.DateExtractor;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class ImageScanService {

//    private final GoogleOCRServiceHTTP googleOCRServiceHTTP = new GoogleOCRServiceHTTP();
//
//    public String scanSingleImageAndExtractDate(File imageFile) {
//
//        try {
//            String extractedText = googleOCRServiceHTTP.detectText(imageFile);
//            String extractedDate = DateExtractor.extractDate(extractedText);
//
//            System.out.println("✅ Extracted date: " + extractedDate);
//            return extractedDate;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "";
//        }
//    }
}
