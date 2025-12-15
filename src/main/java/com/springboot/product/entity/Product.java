package com.springboot.product.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//automatic generate id
    private Long id;
    private String name;
    private String description;
    private Double price;
//    JoinColumn ye join krta hai means yaha  category hai to category_id name feild me save hoga and Category ke table ke id se join ho jayega
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id",nullable = false)
    private Category category;

}
