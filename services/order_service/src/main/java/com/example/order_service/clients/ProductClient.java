package com.example.order_service.clients;

import com.example.order_service.clients.dto.request.LockProductRequest;
import com.example.order_service.clients.dto.request.ProductFilter;
import com.example.order_service.clients.dto.response.ProductRes;

import java.util.List;

public interface ProductClient {
    List<ProductRes> search(ProductFilter productFilter);
//    Boolean lock(LockProductRequest lockProductRequest);

}
