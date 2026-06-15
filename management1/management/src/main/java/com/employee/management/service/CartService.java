package com.employee.management.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.employee.management.dto.CartItemRequest;
import com.employee.management.model.CartItem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import com.employee.management.repository.ProductRepository;
import com.employee.management.repository.StudentRepository;
import com.employee.management.repository.CartItemRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CartService {
    
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    private final CartItemRepository cartItemRepository;


    public Boolean addToCart(Integer studentId, CartItemRequest cartItemRequest) {
    Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProduct().getId());
    if (productOpt.isEmpty()) {
        return false;
    }

    Product product = productOpt.get();
    if (product.getStockQuantity() < cartItemRequest.getQuantity()) {
        return false;
    }

    Optional<Student> studentOpt = studentRepository.findById(studentId);
    if (studentOpt.isEmpty()) {
        return false;
    }

    Student student = studentOpt.get();
    CartItem existingCartItem = cartItemRepository.findByStudentAndProduct(student, product);
    if (existingCartItem == null) {
        CartItem cartItem = new CartItem();
        cartItem.setStudent(student);
        cartItem.setProduct(product);
        cartItem.setQuantity(cartItemRequest.getQuantity());
        cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
        cartItemRepository.save(cartItem);
    } else {
        existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
       existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
        cartItemRepository.save(existingCartItem);
    }

    return true;
}
    
}
