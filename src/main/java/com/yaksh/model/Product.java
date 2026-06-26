package com.yaksh.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@EqualsAndHashCode(exclude = "reviews")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    @Column(length = 1000)
    private String description;
    private int mrpPrice;
    private int sellingPrice;
    private int discountPercent;
    private int quantity;
    private String color;

    @ElementCollection(fetch = FetchType.EAGER) // FIXED: Collection mapping
    private List<String> images = new ArrayList<>();

    private int numRatings;

    @ManyToOne
    @JoinColumn(name = "category_id") // FIXED
    private Category category;

    @ManyToOne
    @JoinColumn(name = "seller_id") // FIXED
    private Seller seller;

    private LocalDateTime createdAt = LocalDateTime.now();
    private String sizes;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.EAGER)
    private List<Review> reviews = new ArrayList<>();
}