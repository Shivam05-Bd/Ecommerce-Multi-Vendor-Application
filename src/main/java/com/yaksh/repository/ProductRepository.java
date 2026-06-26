//package com.yaksh.repository;
//
//import com.yaksh.model.Product;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//
//public interface ProductRepository extends JpaRepository<Product,Long>,
//        JpaSpecificationExecutor<Product> {
//    List<Product> findBySellerId(Long id);
//    //List<Product> findBySellerId(Long id);
//
//    @Query("SELECT p FROM Peoduct P where (:query is null or lower(p.title" +
//    "LIKE lower(concate('%',:query, '%') ) )"+
//            "or(:query is null or lower(p.category.name)))"+
//            "like lower(concat('%',:query,'%')))")
//    List<Product> searchProduct(@Param("query") String query);
//   // Page<Product> findAll(Specification<Product> spec, Pageable pageable);
//}


//package com.yaksh.repository;
//
//import com.yaksh.model.Product;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//
//public interface ProductRepository extends JpaRepository<Product, Long>,
//        JpaSpecificationExecutor<Product> {
//
//    List<Product> findBySellerId(Long id);
//
//    // Fixed Query: Typos and brackets corrected
//    @Query("SELECT p FROM Product p WHERE " +
//            "(:query IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%'))) OR " +
//            "(:query IS NULL OR LOWER(p.category.name) LIKE LOWER(CONCAT('%', :query, '%')))")
//    List<Product> searchProduct(@Param("query") String query);
//}

package com.yaksh.repository;

import com.yaksh.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    List<Product> findBySellerId(Long id);

    @Query("SELECT p FROM Product p WHERE " +
            "(:query IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :query, '%'))) OR " +
            "(:query IS NULL OR LOWER(p.category.name) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Product> searchProduct(@Param("query") String query);
}