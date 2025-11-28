package com.yarago.consultation.client;

import com.yarago.common.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "appointment-service", path = "/appointment-service/api/v1/appointments")
public interface AppointmentServiceClient {

    @GetMapping("/{id}")
    ApiResponse<Object> getAppointmentById(@PathVariable Long id);
}
