package com.yaksh.model;


//import jakarta.persistence.*;
//import lombok.*;
//import org.antlr.v4.runtime.misc.NotNull;
//import org.hibernate.annotations.NotFound;
//
//@Entity
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@EqualsAndHashCode
//public class Category {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Long id;
//
//    private String name;
//
//
//    @NotNull
//    //@Column(unique = true)
//    private String categoryId;
//
//    //@ManyToOne
//    private Category parentCategory;
//
//
//    @NotNull
//    private Integer level;
//}


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String categoryId;

    @ManyToOne
    @JoinColumn(name = "parent_category_id")
    private Category parentCategory;

    private Integer level;
}