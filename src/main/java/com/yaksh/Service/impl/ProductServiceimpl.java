//package com.yaksh.Service.impl;
//
//import com.yaksh.Exception.ProductException;
//import com.yaksh.Request.CreateProductRequest;
//import com.yaksh.Service.ProductService;
//import com.yaksh.model.Category;
//import com.yaksh.model.Product;
//import com.yaksh.model.Seller;
//import com.yaksh.repository.CategoryRepository;
//import com.yaksh.repository.ProductRepository;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.criteria.Join;
//import jakarta.persistence.criteria.Predicate;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.stereotype.Service;
//
//import java.awt.color.ProfileDataException;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
////import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.permissions;
////import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.size;
//
//
//@Service
//@RequiredArgsConstructor
//
//public class ProductServiceimpl implements ProductService {
//    private final ProductRepository productRepository;
//    private final CategoryRepository categoryRepository;
//    @Override
//    public Product createProduct(CreateProductRequest req, Seller seller) {
//        // Level 1 Category
//        Category category1 = categoryRepository.findByCategoryId(req.getCategory());
//        if (category1 == null) {
//            Category category = new Category();
//            category.setCategoryId(req.getCategory());
//            category.setLevel(1);
//            category1 = categoryRepository.save(category);
//        }
//
//        // Level 2 Category
//        Category category2 = categoryRepository.findByCategoryId(req.getCategory2());
//        if (category2 == null) {
//            Category category = new Category();
//            category.setCategoryId(req.getCategory2());
//            category.setLevel(2);
//            category.setParentCategory(category1);
//            category2 = categoryRepository.save(category);
//        }
//
//        // Level 3 Category
//        Category category3 = categoryRepository.findByCategoryId(req.getCategory3());
//        if (category3 == null) {
//            Category category = new Category();
//            category.setCategoryId(req.getCategory3());
//            category.setLevel(3);
//            category.setParentCategory(category2);
//            category3 = categoryRepository.save(category); // Yahan galti thi (category2 save ho raha tha aur return null tha)
//        }
//
//        int discountPercentage = calculateDiscountPercentage(req.getMrpPrice(), req.getSellingPrice());
//
//        Product product = new Product();
//        product.setSeller(seller);
//        product.setCategory(category3); // Level 3 category set karo
//        product.setTitle(req.getTitle());
//        product.setDescription(req.getDescription());
//        product.setCreatedAt(LocalDateTime.now());
//        product.setColor(req.getColor());
//        product.setSellingPrice(req.getSellingPrice());
//        product.setMrpPrice(req.getMrpPrice());
//        product.setImages(req.getImages());
//        product.setSizes(req.getSizes());
//        product.setDiscountPercent(discountPercentage);
//
//        return productRepository.save(product);
//    }
//
//    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
//        if (mrpPrice <= 0) {
//            throw new IllegalArgumentException("Actual price must be greater than 0");
//        }
//        double discount = mrpPrice - sellingPrice;
//        double discountPercentage = (discount / mrpPrice) * 100;
//
//        return (int) discountPercentage;
//    }
//
//    @Override
//    public void deleteProduct(Long productId) throws ProductException {
//        Product product = findProductById(productId);
//        productRepository.delete(product);
//    }
//
//    @Override
//    public Product updateProduct(Long productId, Product product) throws ProductException {
//        findProductById(productId);
//        product.setId(productId);
//        return productRepository.save(product);
//    }
//
//    @Override
//    public Product findProductById(Long productId) throws ProductException {
//        return productRepository.findById(productId).orElseThrow(() ->
//                new ProductException("product not found with id: " + productId));
//
//    }
//
//    @Override
//    public List<Product> searchProducts(String query) {
//
//        return productRepository.searchProduct(query);
//    }
//
//    @Override
//    public Page<Product> getAllProducts(String category, String brand, String color, String sizes, Integer minPrice, Integer maxPrice, Integer minDiscount, String sort, String stock, Integer PageNumber) {
//        Specification<Product> spec = (root, query, criteriaBuilder) -> {
//            List<Predicate> predicates = new ArrayList<>();
//
//            if (category != null) {
//                Join<Object, Object> categoryJoin = root.join("category");
//                predicates.add(criteriaBuilder.equal(categoryJoin.get("categoryId"), category));
//            }
//            if (color != null && !color.isEmpty()) {
//                System.out.println("color " + color);
//                predicates.add(criteriaBuilder.equal(root.get("color"), color));
//
//            }
//            if (sizes != null && !sizes.isEmpty()) {
//                predicates.add(criteriaBuilder.equal(root.get("size"), sizes));
//            }
//
//            if (minPrice != null) {
//                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("sellingPrice")
//                        , minPrice));
//            }
////            if (maxPrice != null) {
////                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("selling price"),
////                        minPrice));
////            }
////
////            if (minDiscount != null) {
////                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discount price"),
////                        minDiscount));
////            }
//            // Sahi column names (Bina space ke jo aapki Entity mein hain)
//            if (maxPrice != null) {
//                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("sellingPrice"), maxPrice));
//            }
//            if (minDiscount != null) {
//                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discountPercent"), minDiscount));
//            }
//
//            if (stock != null) {
//                predicates.add(criteriaBuilder.equal(root.get("stock"),
//                        stock));
//            }
//            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
//        };
//
//        Pageable pageable;
//        if (sort != null && !sort.isEmpty()) {
//            switch (sort) {
//                case "price_low":
//                    pageable = PageRequest.of(PageNumber != null ? PageNumber : 0, 10,
//                            Sort.by("sellingPrice").ascending());
//                    break;
//
//                case "price_high":
//                    pageable = PageRequest.of(PageNumber != null ? PageNumber : 0, 10,
//                            Sort.by("sellingPrice").ascending());
//                    break;
//
//                default:
//                    pageable = PageRequest.of(PageNumber != null ? PageNumber : 0, 10,
//                            Sort.unsorted());
//                    break;
//            }
//        } else {
//            pageable = PageRequest.of(PageNumber != null ? PageNumber : 0, 10, Sort.unsorted());
//        }
//
//        return productRepository.findAll(spec, pageable);
//
////        @Override
////        public List<Product> getProductBySellerId(Long sellerId){
////            return productRepository.findBySellerId(sellerId)
////        }
////    }
//    }
//
//    @Override
//    public List<Product> getProductBySellerId(Long sellerId) {
//        return productRepository.findBySellerId(sellerId);
//        //return List.of();
//    }
//}

package com.yaksh.Service.impl;

import com.yaksh.Exception.ProductException;
import com.yaksh.Request.CreateProductRequest;
import com.yaksh.Service.ProductService;
import com.yaksh.model.Category;
import com.yaksh.model.Product;
import com.yaksh.model.Seller;
import com.yaksh.repository.CategoryRepository;
import com.yaksh.repository.ProductRepository;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceimpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Product createProduct(CreateProductRequest req, Seller seller) {
        // Level 1 Category
        Category category1 = categoryRepository.findByCategoryId(req.getCategory());
        if (category1 == null) {
            Category category = new Category();
            category.setCategoryId(req.getCategory());
            category.setLevel(1);
            category1 = categoryRepository.save(category);
        }

        // Level 2 Category
        Category category2 = categoryRepository.findByCategoryId(req.getCategory2());
        if (category2 == null) {
            Category category = new Category();
            category.setCategoryId(req.getCategory2());
            category.setLevel(2);
            category.setParentCategory(category1);
            category2 = categoryRepository.save(category);
        }

        // Level 3 Category
        Category category3 = categoryRepository.findByCategoryId(req.getCategory3());
        if (category3 == null) {
            Category category = new Category();
            category.setCategoryId(req.getCategory3());
            category.setLevel(3);
            category.setParentCategory(category2);
            category3 = categoryRepository.save(category);
        }

        int discountPercentage = calculateDiscountPercentage(req.getMrpPrice(), req.getSellingPrice());

        Product product = new Product();
        product.setSeller(seller);
        product.setCategory(category3);
        product.setTitle(req.getTitle());
        product.setDescription(req.getDescription());
        product.setCreatedAt(LocalDateTime.now());
        product.setColor(req.getColor());
        product.setSellingPrice(req.getSellingPrice());
        product.setMrpPrice(req.getMrpPrice());
        product.setImages(req.getImages());
        product.setSizes(req.getSizes());
        product.setDiscountPercent(discountPercentage);

        return productRepository.save(product);
    }

    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
        if (mrpPrice <= 0) return 0;
        double discount = mrpPrice - sellingPrice;
        return (int) ((discount / mrpPrice) * 100);
    }

    @Override
    public Product findProductById(Long productId) throws ProductException {
        // CRITICAL FIX: Preventing "The given id must not be null"
        if (productId == null) {
            throw new ProductException("Product ID cannot be null");
        }
        return productRepository.findById(productId).orElseThrow(() ->
                new ProductException("Product not found with id: " + productId));
    }

    @Override
    public void deleteProduct(Long productId) throws ProductException {
        Product product = findProductById(productId);
        productRepository.delete(product);
    }

    @Override
    public Product updateProduct(Long productId, Product product) throws ProductException {
        findProductById(productId);
        product.setId(productId);
        return productRepository.save(product);
    }

    @Override
    public List<Product> searchProducts(String query) {
        return productRepository.searchProduct(query);
    }

    @Override
    public Page<Product> getAllProducts(String category, String brand, String color, String sizes, Integer minPrice, Integer maxPrice, Integer minDiscount, String sort, String stock, Integer PageNumber) {
        Specification<Product> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (category != null) {
                Join<Object, Object> categoryJoin = root.join("category");
                predicates.add(criteriaBuilder.equal(categoryJoin.get("categoryId"), category));
            }
            if (color != null && !color.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("color"), color));
            }
            if (sizes != null && !sizes.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("size"), sizes));
            }
            if (minPrice != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("sellingPrice"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("sellingPrice"), maxPrice));
            }
            if (minDiscount != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discountPercent"), minDiscount));
            }
            if (stock != null) {
                predicates.add(criteriaBuilder.equal(root.get("stock"), stock));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        Pageable pageable;
        int page = (PageNumber != null) ? PageNumber : 0;

        if (sort != null) {
            if (sort.equals("price_low")) {
                pageable = PageRequest.of(page, 10, Sort.by("sellingPrice").ascending());
            } else if (sort.equals("price_high")) {
                pageable = PageRequest.of(page, 10, Sort.by("sellingPrice").descending());
            } else {
                pageable = PageRequest.of(page, 10, Sort.unsorted());
            }
        } else {
            pageable = PageRequest.of(page, 10, Sort.unsorted());
        }

        return productRepository.findAll(spec, pageable);
    }

    @Override
    public List<Product> getProductBySellerId(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }
}