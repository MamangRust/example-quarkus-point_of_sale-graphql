package com.example.domain.requests.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data

public class CreateOrderRequest {
    @NotNull
    
    private Integer merchantId;

    @NotNull
    
    private Integer cashierId;

    @Valid
    @NotNull
    
    private List<CreateOrderItemRequest> items;

}