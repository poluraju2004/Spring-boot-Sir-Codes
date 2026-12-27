package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.Product;
import com.example.demo.models.User;

@Service
public class AggregatorService {

    @Autowired
    private RestTemplate restTemplate;

    public Map<String, Object>
    getUserAndProduct() {

//    	without eureka
        // Fetch all users
//        User[] users =
//                restTemplate.getForObject(
//                        "http://localhost:8081/users",
//                        User[].class
//                );
//
//        // Fetch all products
//        Product[] products =
//                restTemplate.getForObject(
//                        "http://localhost:8083/products",
//                        Product[].class
//                );
//    	
    	
////    	with eureka directly with the help of service names
        
    	User[] users =
    	        restTemplate.getForObject(
    	                "http://USER-MICRO-1/users",
    	                User[].class
    	        );

    	// Fetch all products
    	Product[] products =
    	        restTemplate.getForObject(
    	                "http://PRODUCT-MICRO-3/products",
    	                Product[].class
    	        );
    	

        Map<String, Object> response =
                new HashMap<>();

        // Return complete data
        response.put("users", users);
        response.put("products", products);

        return response;
    }
}
