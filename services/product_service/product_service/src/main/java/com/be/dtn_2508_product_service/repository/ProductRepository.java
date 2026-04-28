package com.be.dtn_2508_product_service.repository;

import com.be.dtn_2508_product_service.entity.Product;
import jakarta.persistence.LockModeType;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends
        JpaRepository<Product, String>,
        JpaSpecificationExecutor<Product> {

    boolean existsByName(@NotEmpty String name);

    List<Product> findByIdIn(List<String> ids);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p from Product p where p.id in :ids")
    List<Product> findByIdInForUpdate(@Param("ids") List<String> ids);

}