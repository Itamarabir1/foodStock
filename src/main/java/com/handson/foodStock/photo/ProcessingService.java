package com.handson.foodStock.photo;
import com.handson.foodStock.model.Product;
import com.handson.foodStock.model.ProductService;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;


@Service
public class ProcessingService {


        private final ImageStorageService imageStorageService;
        private final OCR ocr;
        private final ProductService productService;
        private final DateExtractor dateExtractor;


        public ProcessingService(ImageStorageService imageStorageService,
                                             OCR ocr,
                                             ProductService productService,
                                             DateExtractor dateExtractor) {
            this.imageStorageService = imageStorageService;
            this.ocr = ocr;
            this.productService = productService;
            this.dateExtractor=dateExtractor;
        }

        /**
         * מפעיל את כל השרשרת: שמירת תמונה, OCR והוצאת תאריך.
         * יוצר ושומר מוצר במונגו
         */


            public void processProductImage(String chatId, String filePath, String productName, int quantity) throws IOException {
                // 1. הורדת תמונה
                File imageFile = imageStorageService.downloadAndSave(filePath);

                // 2. סריקת תמונה
                String ocrText = ocr.scanImage(imageFile);

                // 3. חילוץ תאריך
                String expiryDate = dateExtractor.extractDate(ocrText);

                // 4. יצירת מוצר ושמירה
                Product product = new Product();
                product.setName(productName);
                product.setQuantity(quantity);
                product.setImagePath(imageFile.getAbsolutePath());


                productService.save(product);
            }

}
