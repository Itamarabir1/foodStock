package com.handson.foodStock.model;

import com.handson.foodStock.photo.S3StorageService;
import com.handson.foodStock.repository.ProductRepository;
import com.handson.foodStock.service.ImageScanService;
import com.handson.foodStock.service.PhotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ImageScanService imageScanService;
    private final ProductRepository productRepository;
    private final PhotoService photoService;
    private S3StorageService s3StorageService;

    @Autowired
    public ProductService(ImageScanService imageScanService, ProductRepository productRepository, PhotoService photoService, S3StorageService s3StorageService) {
        this.imageScanService = imageScanService;
        this.productRepository = productRepository;
        this.photoService=photoService;
        this.s3StorageService=s3StorageService;

    }
    public Product getById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }
    public List<Product> getProductsByNameSortedByExpiry(String name) {
        List<Product> products = productRepository.findByName(name);
        if (products.isEmpty()) {
            throw new RuntimeException("לא נמצאו מוצרים בשם: " + name);
        }
        // ממיינים לפי תאריך תפוגה מהכי מוקדם להכי מאוחר
        products.sort(Comparator.comparing(Product::getExpiryDate));
        return products;
    }



    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }


    public Product getProductById(String id) {
        return productRepository.findById(id).orElse(null);
    }


    // מתודה זמנית לבדיקה

//    public Product createProductFromRequest(ProductRequest request) {
//        Product product = new Product();
//        product.setName(request.getName());
//        product.setQuantity(request.getQuantity());
//        // התמונה והתאריך כבר מגיעים מהטלגרם
//        return saveProduct(product);
//    }




    //חשוב!!
    public Product save(Product product) {
        System.out.println("Saving product ");
        return productRepository.save(product); // נשמר במונגו

    }
//    public void deleteProduct(String id) {
//
//        Product product = productRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//
//        // 1. מחיקת תמונה מ-S3
//        s3StorageService.deleteFile(product.getImageKey());
//
//        // 2. מחיקת המוצר מהמונגו
//        productRepository.deleteById(id);
//    }

    public Product decreaseProductQuantity(String id, int amount) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("מוצר עם ה-ID הזה לא נמצא"));

        if (amount <= 0) {
            throw new IllegalArgumentException("הכמות להפחתה חייבת להיות מספר חיובי");
        }

        int newQuantity = product.getQuantity() - amount;
        product.setQuantity(newQuantity);

        Product productToReturn = new Product(product); // יוצרים עותק להחזרה

        if (newQuantity == 0) {
            // מוחקים את המוצר מהDB
            productRepository.deleteById(id);
        } else {
            // מעדכנים את הכמות בDB
            productRepository.save(product);
        }

        return productToReturn; // מחזירים את המוצר כולל כמות 0
    }




    public boolean deleteProductByNameAndExpiry(String name, String expiryDate) {

        List<Product> products =
                productRepository.findByNameAndExpiryDate(name, expiryDate);

        if (products.isEmpty()) {
            return false;
        }

        Product product = products.get(0);

        // מחיקת תמונה מ-AWS
        if (product.getImageKey() != null && !product.getImageKey().isEmpty()) {
            s3StorageService.deleteFile(product.getImageKey());
        }

        // מחיקה ממונגו
        productRepository.delete(product);

        return true;
    }
    public List<Product> deleteProductById(String id) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ה-ID לא יכול להיות ריק");
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("מוצר עם ID כזה לא קיים"));

        // מחיקה של תמונה מ-AWS אם קיימת
        if (product.getImageKey() != null && !product.getImageKey().isEmpty()) {
            s3StorageService.deleteFile(product.getImageKey());
        }

        // מחיקת המוצר מהמונגו
        productRepository.deleteById(id);

        // מחזירים את כל המוצרים שנשארו
        return productRepository.findAll(); // אם אין מוצרים, הרשימה ריקה
    }



    public boolean reduceQuantity(Product product, int quantity) {
        if (product.getQuantity() < quantity) return false;

        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
        return true;
    }

    public Product resolveProduct(String name, String expiryDate) {
        List<Product> products = productRepository.findByNameAndExpiryDate(name, expiryDate);
        if (products.isEmpty()) return null;
        if (products.size() == 1) return products.get(0);
        // אם יש יותר ממוצר אחד עם אותו שם ותוקף, נוכל להחזיר את הראשון או לזרוק חריגה
        return products.get(0);
    }


    // 1️⃣ חיפוש מוצרים לפי שם
    public List<Product> findProductsByName(String name) {
        return productRepository.findByName(name); // צריך לממש findByName ב-Repository
    }

    // 2️⃣ הורדת כמות ממוצר
    public Product decreaseProductAmount(String productId, int amount) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() < amount) {
            throw new RuntimeException("Not enough quantity");
        }

        product.setQuantity(product.getQuantity() - amount);
        return productRepository.save(product);
    }

    // 3️⃣ מחיקת מוצר כולל תמונה ב-AWS
    public Product deleteProduct(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // מחיקה מ-S3
        if (product.getImageKey() != null) {
            s3StorageService.deleteFile(product.getImageKey());
        }

        productRepository.delete(product);
        return product;
    }
    public List<Product> getProductsExpiringNextMonth() {
        LocalDate today = LocalDate.now();
        LocalDate nextMonth = today.plusMonths(1);

        // מוצאים את כל המוצרים שהתאריך שלהם בין היום לחודש הבא
        List<Product> expiringProducts = productRepository.findAll().stream()
                .filter(p -> !p.getExpiryDate().isBefore(today) && !p.getExpiryDate().isAfter(nextMonth))
                .sorted(Comparator.comparing(Product::getExpiryDate)) // מסדרים לפי תאריך מהכי מוקדם
                .toList();

        return expiringProducts;
    }


    public int getTotalQuantityByName(String name) {
        List<Product> products = productRepository.findByName(name);
        int totalQuantity;
        if (products.isEmpty()) {
            throw new RuntimeException("No products found with name: " + name);
        }

        // מחברים את הכמויות של כל המוצרים עם השם הזה
        totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        return totalQuantity;
    }
    public List<Product> getExpiredProducts() {
        LocalDate today = LocalDate.now();
        return productRepository.findAll().stream()
                .filter(product -> product.getExpiryDate() != null && product.getExpiryDate().isBefore(today))
                .collect(Collectors.toList());
    }

}
