package com.handson.foodStock.repository;


import com.handson.foodStock.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByNameAndExpiryDate(String name, String expiryDate);
    List<Product> findByName(String name);

}
