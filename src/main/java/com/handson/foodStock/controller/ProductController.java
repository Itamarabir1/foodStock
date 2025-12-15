package com.handson.foodStock.controller;

import com.handson.foodStock.model.Product;
import com.handson.foodStock.model.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "collection_products", description = "ניהול מוצרי מזון")

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    @Operation(summary = "רשימת כל המוצרים", description = "Click to view all products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PatchMapping("/{ID}/decrease")
    @Operation(summary = "עדכון כמות של מוצר לפי ID", description = "What's the quantity you want to decrease from the product?")
    @PutMapping("/decreaseQuantity")

    public ResponseEntity<Product> decreaseQuantity(@RequestParam String id, @RequestParam int amount) {
        try {
            Product product = productService.decreaseProductQuantity(id, amount);
            return ResponseEntity.ok(product);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }




    @GetMapping("/by-name")
    @Operation(summary = "מחזיר את כל המוצרים על  יד שם המוצר, כשהתוקף בסדר עולה", description = "What's the quantity you want to decrease from the product?")
    public ResponseEntity<List<Product>> getProductsByName(@RequestParam String name) {
        List<Product> products = productService.getProductsByNameSortedByExpiry(name);
        return ResponseEntity.ok(products);
    }


    @DeleteMapping("/deleteById")
    @Operation(summary = "מחיקת מוצר לפי ID", description = "מחק מוצר ומחזיר את כל המוצרים שנותרו")
    public ResponseEntity<?> deleteProductById(@RequestParam String id) {
        try {
            List<Product> remainingProducts = productService.deleteProductById(id);
            return ResponseEntity.ok(remainingProducts);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity
                    .badRequest()
                    .body(ex.getMessage());

        } catch (RuntimeException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }



    @GetMapping("/expiring-soon")
    @Operation(summary = "מוצרים שפג תוקף שלהם מתקרב", description = "מוצרים שפג תוקף שלהם בחודש הקרוב")
    public ResponseEntity<?> expiringNextMonth() {
        List<Product> expiringProducts = productService.getProductsExpiringNextMonth();

        if (expiringProducts.isEmpty()) {
            return ResponseEntity.ok("כל המוצרים תקינים, אין מוצרים שפג תוקפם מתקרב.");
        }
        return ResponseEntity.ok(expiringProducts);
    }
    @GetMapping("/total-quantity")
    @Operation(summary = "סך הכמות של מוצר לפי שם", description = "מחזיר את סך הכמות של כל המוצרים עם שם זה")
    public ResponseEntity<?> getTotalQuantity(@RequestParam String name) {
        try {
            int totalQuantity = productService.getTotalQuantityByName(name);
            return ResponseEntity.ok("סך הכמות של " + name + " היא: " + totalQuantity);
        } catch (RuntimeException ex) {
            // אם לא קיים מוצר עם שם כזה, מחזירים הודעה למשתמש
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }












}
