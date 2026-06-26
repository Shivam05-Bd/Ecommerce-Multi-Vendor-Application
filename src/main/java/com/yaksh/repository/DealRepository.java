package com.yaksh.repository;

import com.yaksh.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;

//import java.lang.ScopedValue;

public interface DealRepository extends JpaRepository<Deal,Long>{
    <T> ThreadLocal<T> findById(Deal id);
}
