package com.yarago.consultation.client;

import com.yarago.common.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "auth-service", path = "/auth-service/api/v1/users")
public interface AuthServiceClient {

    @GetMapping("/{id}")
    ApiResponse<Object> getUserById(@PathVariable Long id);
}
