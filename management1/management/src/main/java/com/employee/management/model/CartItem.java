package com.employee.management.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Data
@Entity(name="cart_items")
@AllArgsConstructor
@NoArgsConstructor

public class CartItem {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne //many cart items can belong to one student.ex: one student can have multiple items in their cart.
    //  This establishes a many-to-one relationship between CartItem and Student.
    @JoinColumn(name="student_id",nullable=false) // nullable= false means that every cart item must be associated with a student. It cannot exist without a student reference.
    private Student student;
    @ManyToOne // many cart items can belong to one product. ex: one product can be in multiple students' carts.
    @JoinColumn(name="product_id",nullable=false) //
    private Product product;
    private Integer quantity;   
    private BigDecimal price;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
