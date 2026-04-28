package com.example.order_service.clients.impl;

import com.example.order_service.clients.ProductClient;
import com.example.order_service.clients.PromotionClient;
import com.example.order_service.clients.dto.request.ProductFilter;
import com.example.order_service.clients.dto.response.ProductRes;
import com.example.order_service.clients.dto.response.PromotionRes;
import com.example.order_service.common.BaseResponse;
import com.example.order_service.exception.ApplicationException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PromotionClientImpl implements PromotionClient {
    private final WebClient.Builder webClientBuilder;


    @Override
    public PromotionRes getByCode(String code) {

        BaseResponse<PromotionRes> response = webClientBuilder.build()
                .get()
                .uri("http://localhost:8012/api/v1/promotions/{code}", code)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(new ParameterizedTypeReference<BaseResponse<Object>>() {})
                                .flatMap(errorResponse ->
                                        Mono.error(new ApplicationException(errorResponse.getMessage()))
                                )
                )
                .bodyToMono(new ParameterizedTypeReference<BaseResponse<PromotionRes>>() {
                })
                .block();

        if(response == null){
            throw new ApplicationException("call product service error");
        }

        return response.getData();
    }
}
