package com.employee.management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.management.dto.CartItemRequest;
import com.employee.management.service.CartService;

import lombok.RequiredArgsConstructor;

// import com.employee.management.dto.CartItemRequest;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    @PostMapping
    public ResponseEntity<String> addToCart(
        @RequestHeader("X-Student-ID") Integer studentId,
        @RequestBody CartItemRequest cartItemRequest){
        // Logic to add item to cart for the student
        if(cartService.addToCart(studentId,cartItemRequest)){
            return ResponseEntity.status(HttpStatus.CREATED).build();

        }
        return ResponseEntity.badRequest().body("Product is out of stock or Student not found");

    }
    
    
}
