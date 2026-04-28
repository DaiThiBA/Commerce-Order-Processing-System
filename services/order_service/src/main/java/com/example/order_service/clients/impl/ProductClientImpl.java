package com.example.order_service.clients.impl;

import com.example.order_service.clients.ProductClient;
import com.example.order_service.clients.dto.request.LockProductRequest;
import com.example.order_service.clients.dto.request.ProductFilter;
import com.example.order_service.clients.dto.response.ProductRes;
import com.example.order_service.common.BaseResponse;
import com.example.order_service.exception.ApplicationException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;


@Component
@RequiredArgsConstructor
public class ProductClientImpl implements ProductClient {

    private final WebClient.Builder webClientBuilder;

    @Value("${services.product.url}")
    private String productServiceUrl;

    @Override
    public List<ProductRes> search(ProductFilter productFilter) {
        String uri = productServiceUrl + "/search";

        BaseResponse<List<ProductRes>> response = webClientBuilder.build()
                .post()
                .uri(uri)
                .bodyValue(productFilter)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<BaseResponse<List<ProductRes>>>() {
                })
                .block();

        if(response == null){
            throw new ApplicationException("call product service error");
        }

        return response.getData();
    }

//    @Override
//    public Boolean lock(LockProductRequest lockProductRequest) {
//        BaseResponse<Boolean> response = webClientBuilder.build()
//                .put()
//                .uri("http://localhost:8011/api/v1/products/lock")
//                .bodyValue(lockProductRequest)
//                .retrieve()
//                .bodyToMono(new ParameterizedTypeReference<BaseResponse<Boolean>>() {
//                })
//                .block();
//
//        if(response == null){
//            throw new ApplicationException("call product lock error");
//        }
//
//        return response.getData();
//    }
}
