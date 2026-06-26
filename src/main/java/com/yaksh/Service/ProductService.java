package com.yaksh.Service;

import com.yaksh.Exception.ProductException;
import com.yaksh.Request.CreateProductRequest;
import com.yaksh.model.Product;
import com.yaksh.model.Seller;
import org.springframework.data.domain.Page;

import javax.swing.plaf.PanelUI;
import java.security.PublicKey;
import java.util.List;

public interface ProductService {
    public Product createProduct(CreateProductRequest req, Seller seller);
    public void deleteProduct(Long productId) throws ProductException;
    public Product updateProduct(Long productId, Product product) throws ProductException;
    Product findProductById(Long productId) throws ProductException;
    List<Product> searchProducts(String query);
    public Page<Product> getAllProducts(
            String category,
            String brand,
            String color,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer PageNumber
    );
    List<Product> getProductBySellerId(Long sellerId);



}
