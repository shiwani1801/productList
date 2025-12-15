package com.springboot.product.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String name;
//category has list of product
    //cascade =if we want to delete element from other class ex category me se elemnt delete kia to product table me se bhi delete hona chahiye
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL , fetch =FetchType.EAGER)
    private List<Product> products=new ArrayList<>();// assign empty list otherwise it get null while iterating
}
